-- 1.用户表 (Users) - 存储所有用户信息
CREATE TABLE Users (
  user_id INT AUTO_INCREMENT PRIMARY KEY,  -- 用户ID
  username VARCHAR(50) ,    -- 用户名（登录用）
  password_hash VARCHAR(255) NOT NULL,     -- 密码哈希值 (BCrypt)
  real_name VARCHAR(50) ,           -- 真实姓名
  email VARCHAR(100) UNIQUE,                -- 邮箱
  role ENUM('student', 'teacher', 'admin') NOT NULL, -- 角色
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP -- 创建时间
);

-- 2.学科表 (Subjects) - 课程分类（如数学、计算机）
CREATE TABLE Subjects (
  subject_id INT AUTO_INCREMENT PRIMARY KEY,
  subject_name VARCHAR(100) UNIQUE NOT NULL -- 学科名称 (如 "高等数学")
);

-- 3. 学生-课程关联表 (Joined_Courses) - 学生加入的课程
CREATE TABLE Joined_Courses (
  course_id INT NOT NULL,
  student_id INT NOT NULL,
  PRIMARY KEY (course_id, student_id),
  FOREIGN KEY (course_id) REFERENCES Courses(course_id) ON DELETE CASCADE,
  FOREIGN KEY (student_id) REFERENCES Users(user_id) ON DELETE CASCADE
);

-- .用户申请表 (Application) - 存储用户的申请信息
CREATE TABLE application(
    id BIGINT NOT NULL AUTO_INCREMENT,
    applicant_id INT,
    is_handled TINYINT(1) DEFAULT 0, -- 是否处理，0表示未处理，1表示已处理
		apply_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP(),
		is_passed TINYINT(1) DEFAULT 0
    PRIMARY KEY(id),
    FOREIGN KEY(applicant_id) REFERENCES users(user_id)
);

-- 5.群聊表 (ChatGroup) - 存储群聊信息
CREATE TABLE ChatGroup (
  group_id INT AUTO_INCREMENT PRIMARY KEY,
  group_name VARCHAR(100) NOT NULL,        -- 新增：群聊名称（建议添加）
  group_master INT NOT NULL,               -- 群主（创建者）
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (group_master) REFERENCES Users(user_id) ON DELETE CASCADE
);

-- 6.用户-群聊关联表 (UserChatGroup) - 用户加入的群聊
CREATE TABLE UserChatGroup (
  user_id INT NOT NULL,
  group_id INT NOT NULL,
  joined_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,  -- 加入时间
  role ENUM('member', 'admin') DEFAULT 'member',  -- 成员角色（扩展权限）
  PRIMARY KEY (user_id, group_id),                -- 复合主键防止重复关联
  FOREIGN KEY (user_id) REFERENCES Users(user_id) ON DELETE CASCADE,
  FOREIGN KEY (group_id) REFERENCES ChatGroup(group_id) ON DELETE CASCADE
);

-- 7.群聊历史消息表 (GroupChatHistory) - 存储群聊中的历史消息
CREATE TABLE `group_chat_history` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '消息唯一主键（自增）',
  `group_id` BIGINT NOT NULL COMMENT '群聊ID（关联群聊表group.id）',
  `from_user_id` BIGINT NOT NULL COMMENT '发送者用户ID（关联用户表user.id）',
  `from_user_name` VARCHAR(50) NOT NULL COMMENT '发送者用户名（冗余存储，消息发送时的昵称）',
  `message` TEXT NOT NULL COMMENT '消息内容',
  `send_time` DATETIME(3) NOT NULL COMMENT '发送时间（精确到毫秒）',
  `message_type` VARCHAR(20) NOT NULL DEFAULT 'text' COMMENT '消息类型（text/image/file/system等）',
  PRIMARY KEY (`id`),
  -- 优化“查询某群聊的历史消息并按时间排序”的场景
  INDEX `idx_group_time` (`group_id`, `send_time`),
  -- 优化“查询用户A在某群聊中发送的消息”的场景
  INDEX `idx_group_from_time` (`group_id`, `from_user_id`, `send_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='群聊历史消息表';

-- 8.私聊历史消息表 (UserChatHistory) - 存储用户之间的私聊消息
CREATE TABLE `user_chat_history` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '消息唯一主键（自增）',
  `from_user_id` BIGINT NOT NULL COMMENT '发送者用户ID（关联用户表user.id）',
  `to_user_id` BIGINT NOT NULL COMMENT '接收者用户ID（关联用户表user.id）',
  `message` TEXT NOT NULL COMMENT '消息内容',
  `send_time` DATETIME(3) NOT NULL COMMENT '发送时间（精确到毫秒）',
  `is_read` TINYINT NOT NULL DEFAULT 0 COMMENT '是否已读（0-未读，1-已读）',
  `message_type` VARCHAR(20) NOT NULL DEFAULT 'text' COMMENT '消息类型（text/image/file/system等）',
  PRIMARY KEY (`id`),
  -- 优化“查询A与B的聊天记录并按时间排序”的场景
  INDEX `idx_from_to_time` (`from_user_id`, `to_user_id`, `send_time`),
  -- 优化“查询用户B收到的所有消息”的场景
  INDEX `idx_to_time` (`to_user_id`, `send_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户私聊历史消息表';


-- 9.课程表 (Courses) - 存储课程元信息
CREATE TABLE Courses (
  course_id INT AUTO_INCREMENT PRIMARY KEY,
  course_name VARCHAR(200) NOT NULL,       -- 课程名称
  description TEXT,                        -- 课程简介
  teacher_id INT NOT NULL,                 -- 授课教师ID
  subject_id INT NOT NULL,                 -- 所属学科ID
  thumbnail_url VARCHAR(255),              -- 课程封面图URL
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (teacher_id) REFERENCES Users(user_id) ON DELETE CASCADE,
  FOREIGN KEY (subject_id) REFERENCES Subjects(subject_id) ON DELETE CASCADE
);

-- 10. 章节表 (Chapters) - 课程下的章节结构
CREATE TABLE Chapters (
  chapter_id INT AUTO_INCREMENT PRIMARY KEY,
  course_id INT NOT NULL,                  -- 所属课程ID
  chapter_title VARCHAR(200) NOT NULL,     -- 章节标题
  chapter_order INT NOT NULL,              -- 章节顺序 (1,2,3...)
  FOREIGN KEY (course_id) REFERENCES Courses(course_id) ON DELETE CASCADE
);

-- 11. 学习资料表 (Materials) - 章节下的具体资源
CREATE TABLE Materials (
  material_id INT AUTO_INCREMENT PRIMARY KEY,
  chapter_id INT NOT NULL,                 -- 所属章节ID
  material_type ENUM('video', 'pdf', 'ppt', 'text', 'link') NOT NULL, -- 资料类型
  title VARCHAR(200) NOT NULL,             -- 资料标题
  url VARCHAR(255) NOT NULL,               -- 资源URL或文件路径
  FOREIGN KEY (chapter_id) REFERENCES Chapters(chapter_id) ON DELETE CASCADE
);

-- 12. 作业表 (Assignments) - 教师发布的作业
CREATE TABLE Assignments (
  assignment_id INT AUTO_INCREMENT PRIMARY KEY,
  course_id INT NOT NULL,                  -- 所属课程ID
  title VARCHAR(200) NOT NULL,             -- 作业标题
  description TEXT,                        -- 作业描述
  deadline DATETIME NOT NULL,              -- 截止时间
  attachment_url VARCHAR(255),             -- 附件URL (教师上传)
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (course_id) REFERENCES Courses(course_id) ON DELETE CASCADE
);

-- 13. 作业提交表 (Submissions) - 学生提交的作业
CREATE TABLE Submissions (
  submission_id INT AUTO_INCREMENT PRIMARY KEY,
  assignment_id INT NOT NULL,              -- 所属作业ID
  student_id INT NOT NULL,                 -- 提交学生ID
  content TEXT,                            -- 文本答案
  attachment_url VARCHAR(255),             -- 学生附件URL
  submitted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, -- 提交时间
  grade FLOAT,                             -- 成绩 (教师批改后)
  feedback TEXT,                           -- 教师评语
  FOREIGN KEY (assignment_id) REFERENCES Assignments(assignment_id) ON DELETE CASCADE,
  FOREIGN KEY (student_id) REFERENCES Users(user_id) ON DELETE CASCADE
);

-- 14. 收藏表 (Favorites) - 学生收藏课程
CREATE TABLE Favorites (
  user_id INT NOT NULL,                    -- 学生ID
  course_id INT NOT NULL,                  -- 被收藏课程ID
  favorited_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, -- 收藏时间
  PRIMARY KEY (user_id, course_id),        -- 联合主键
  FOREIGN KEY (user_id) REFERENCES Users(user_id) ON DELETE CASCADE,
  FOREIGN KEY (course_id) REFERENCES Courses(course_id) ON DELETE CASCADE
);

-- 15. 学习进度表 (Progress) - 跟踪学生学习状态 (关键！)
CREATE TABLE Progress (
  user_id INT NOT NULL,                    -- 学生ID
  material_id INT NOT NULL,                -- 学习资料ID
  is_completed BOOLEAN DEFAULT FALSE,      -- 是否完成学习
  PRIMARY KEY (user_id, material_id),      -- 联合主键
  FOREIGN KEY (user_id) REFERENCES Users(user_id) ON DELETE CASCADE,
  FOREIGN KEY (material_id) REFERENCES Materials(material_id) ON DELETE CASCADE
);

-- 16. MySQL备份记录表 (mysql_backups) - 存储MySQL数据库备份信息
CREATE TABLE IF NOT EXISTS `mysql_backups` (
  `id` INT(11) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `mysql_ip` VARCHAR(15) DEFAULT 'localhost' COMMENT '数据库IP（默认localhost）',
  `mysql_port` VARCHAR(5) DEFAULT '3306' COMMENT '数据库端口（默认3306）',
  `database_name` VARCHAR(50) NOT NULL COMMENT '数据库名称',
  `backups_path` VARCHAR(100) NOT NULL COMMENT '备份文件存储路径',
  `backups_name` VARCHAR(50) NOT NULL COMMENT '备份文件名称（含.sql后缀）',
  `mysql_cmd` VARCHAR(500) DEFAULT NULL COMMENT '备份命令（便于排查问题）',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '备份时间（默认当前时间）',
  `status` TINYINT(1) DEFAULT 1 COMMENT '数据状态（1正常，0无效，默认正常）',
  PRIMARY KEY (`id`),
  INDEX `idx_db_backup` (database_name, create_time) USING BTREE COMMENT '按数据库名+备份时间索引，查询更快'
) ENGINE=INNODB AUTO_INCREMENT=1 CHARSET=UTF8 COMMENT 'MySQL备份记录表';

-- 17. 权限表 (permissions) - 存储系统中所有权限点
CREATE TABLE permissions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '权限ID',
    permission_code VARCHAR(50) NOT NULL UNIQUE COMMENT '权限代码(如:user:add)',
    permission_name VARCHAR(100) NOT NULL COMMENT '权限名称'
) COMMENT '权限表';

-- 18. 角色权限关联表 (role_permissions) - 存储角色与权限的多对多关系
CREATE TABLE role_permissions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '关联ID',
    role VARCHAR(50) NOT NULL COMMENT '角色标识(与users表中的role字段对应)',
    permission_code VARCHAR(50) NOT NULL COMMENT '权限代码',
    FOREIGN KEY (permission_code) REFERENCES permissions(permission_code),
    INDEX idx_role (role)
) COMMENT '角色权限关联表';

-- 19. RSA密钥对存储表 (rsa_key_pair) - 存储系统中所有RSA密钥对
CREATE TABLE rsa_key_pair (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  public_key text NOT NULL COMMENT 'RSA公钥',
  private_key text NOT NULL COMMENT 'RSA私钥',
  key_size int NOT NULL DEFAULT '2048' COMMENT '密钥长度（2048/4096位）',
  create_time datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='RSA密钥对存储表';


CREATE OR REPLACE VIEW course_detail_view AS
SELECT
	courses.course_id,
	courses.description,
	subjects.subject_name,
	chapters.chapter_id,
	chapters.chapter_order,
	chapters.chapter_title
FROM courses
LEFT JOIN chapters ON courses.course_id=chapters.course_id
LEFT JOIN subjects ON courses.subject_id=subjects.subject_id


CREATE OR REPLACE VIEW assignments_list AS
SELECT 
    joined_course.student_id,
    assignments.course_id,
    courses.course_name,
    assignments.assignment_id,
    assignments.title AS assignment_title,
    assignments.description AS assignment_description,
    assignments.deadline,
    assignments.attachment_url,
    CASE 
        WHEN submissions.submission_id IS NOT NULL THEN 1 
        ELSE 0 
    END AS is_submitted,
    submissions.submitted_at,
    submissions.grade,
    submissions.feedback,
    -- 新增的截止标识列
    CASE 
        WHEN assignments.deadline < NOW() THEN 1 
        ELSE 0 
    END AS is_expired
FROM assignments
INNER JOIN joined_course ON assignments.course_id = joined_course.course_id
JOIN courses ON assignments.course_id = courses.course_id
LEFT JOIN submissions ON assignments.assignment_id = submissions.assignment_id AND joined_course.student_id = submissions.student_id;

CREATE OR REPLACE VIEW assignments_list_teacher AS
SELECT
	assignments.assignment_id,
	assignments.title,
	assignments.description,
	assignments.deadline,
	assignments.attachment_url,
	assignments.created_at,
	assignments.course_id,
	users.user_id AS teacher_id
FROM users
JOIN courses ON courses.teacher_id=users.user_id
JOIN assignments ON courses.course_id=assignments.course_id


CREATE OR REPLACE VIEW submission_view AS
SELECT
	submissions.submission_id,
	submissions.assignment_id,
	assignments.title AS assignment_title,
	submissions.student_id,
	u1.real_name AS student_name, 
	submissions.content,
	submissions.attachment_url,
	submissions.submitted_at,
	submissions.grade,
	submissions.feedback,
	u2.user_id AS teacher_id
FROM submissions
JOIN users u1 ON u1.user_id=submissions.student_id
JOIN assignments ON assignments.assignment_id=submissions.assignment_id
JOIN courses ON assignments.course_id=courses.course_id
JOIN users u2 ON courses.teacher_id=u2.user_id


CREATE OR REPLACE VIEW course_detail_view AS
SELECT
	courses.course_id,
	courses.description,
	subjects.subject_name,
	chapters.chapter_id,
	chapters.chapter_order,
	chapters.chapter_title
FROM courses
LEFT JOIN chapters ON courses.course_id=chapters.course_id
LEFT JOIN subjects ON courses.subject_id=subjects.subject_id


CREATE OR REPLACE VIEW course_list AS
SELECT
	courses.course_id,
	courses.course_name,
	courses.thumbnail_url,
	users.real_name AS teacher_name
FROM courses
LEFT JOIN users ON courses.teacher_id=users.user_id;


CREATE OR REPLACE VIEW course_progress AS
SELECT
    p.user_id,
    c.course_id,
    c.course_name,
    -- 课程总资料数量
    (SELECT COUNT(*) 
     FROM materials m2
     JOIN chapters ch2 ON m2.chapter_id = ch2.chapter_id
     WHERE ch2.course_id = c.course_id) AS total_materials,
    -- 课程完成资料数量
    (SELECT COUNT(*) 
     FROM progress p2
     JOIN materials m2 ON p2.material_id = m2.material_id
     JOIN chapters ch2 ON m2.chapter_id = ch2.chapter_id
     WHERE p2.user_id = p.user_id 
       AND ch2.course_id = c.course_id 
       AND p2.is_completed = true) AS completed_materials
FROM progress p
JOIN materials m ON p.material_id = m.material_id
JOIN chapters ch ON m.chapter_id = ch.chapter_id
JOIN courses c ON c.course_id = ch.course_id
GROUP BY p.user_id, c.course_id, c.course_name;


CREATE OR REPLACE VIEW favorite_course_list AS
SELECT
	favorites.user_id,
	courses.course_id,
	courses.course_name,
	courses.thumbnail_url,
	users.real_name AS teacher_name
FROM courses
LEFT JOIN users ON courses.teacher_id=users.user_id
LEFT JOIN favorites ON courses.course_id=favorites.course_id

CREATE OR REPLACE VIEW material_finished AS
SELECT
    p.user_id,
    p.material_id,
		m.title AS material_title,
		c.course_id,
    c.course_name,
		m.url
FROM progress p
JOIN materials m ON p.material_id = m.material_id
JOIN chapters ch ON m.chapter_id = ch.chapter_id
JOIN courses c ON c.course_id = ch.course_id
WHERE p.is_completed=TRUE;

CREATE OR REPLACE VIEW material_unfinished AS 
SELECT
    u.user_id,
    m.material_id,
    m.title AS material_title,
    c.course_id,
    c.course_name,
    m.url

FROM users u
JOIN materials m
JOIN chapters ch ON m.chapter_id = ch.chapter_id
JOIN courses c ON ch.course_id = c.course_id
WHERE NOT EXISTS (
    SELECT 1 
    FROM progress p 
    WHERE p.user_id = u.user_id 
    AND p.material_id = m.material_id
)
AND EXISTS (
    SELECT 1 
    FROM progress p2
    JOIN materials m2 ON p2.material_id = m2.material_id
    JOIN chapters ch2 ON m2.chapter_id = ch2.chapter_id
    WHERE p2.user_id = u.user_id 
    AND ch2.course_id = c.course_id
);


CREATE OR REPLACE VIEW progress_view AS
SELECT
    p.user_id,
    p.is_completed,
    p.material_id,
		c.course_id,
    c.course_name,
    -- 课程总资料数量
    (SELECT COUNT(*) 
     FROM materials m2
     JOIN chapters ch2 ON m2.chapter_id = ch2.chapter_id
     WHERE ch2.course_id = c.course_id) AS total_materials,
    -- 课程完成资料数量
    (SELECT COUNT(*) 
     FROM progress p2
     JOIN materials m2 ON p2.material_id = m2.material_id
     JOIN chapters ch2 ON m2.chapter_id = ch2.chapter_id
     WHERE p2.user_id = p.user_id 
       AND ch2.course_id = c.course_id 
       AND p2.is_completed = true) AS completed_materials
FROM progress p
JOIN materials m ON p.material_id = m.material_id
JOIN chapters ch ON m.chapter_id = ch.chapter_id
JOIN courses c ON c.course_id = ch.course_id;



CREATE OR REPLACE VIEW submission_view AS
SELECT
	submissions.submission_id,
	submissions.assignment_id,
	assignments.title AS assignment_title,
	submissions.student_id,
	u1.real_name AS student_name, 
	submissions.content,
	submissions.attachment_url,
	submissions.submitted_at,
	submissions.grade,
	submissions.feedback,
	u2.user_id AS teacher_id
FROM submissions
JOIN users u1 ON u1.user_id=submissions.student_id
JOIN assignments ON assignments.assignment_id=submissions.assignment_id
JOIN courses ON assignments.course_id=courses.course_id
JOIN users u2 ON courses.teacher_id=u2.user_id;

SELECT
  `application`.`is_handled` AS `is_handled`,
  `application`.`is_passed` AS `is_passed`,
  `application`.`apply_time` AS `apply_time`,
  `users`.`user_id` AS `user_id`,
  `users`.`real_name` AS `applicant_name`,
  `application`.`id` AS `id` 
FROM
  (
    `application`
    JOIN `users` ON ((
      `application`.`applicant_id` = `users`.`user_id` 
  )));