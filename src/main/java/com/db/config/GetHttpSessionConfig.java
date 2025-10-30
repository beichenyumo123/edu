//package com.db.config;
//
//import jakarta.servlet.http.HttpSession;
//import jakarta.websocket.HandshakeResponse;
//import jakarta.websocket.server.HandshakeRequest;
//import jakarta.websocket.server.ServerEndpointConfig;
//
//public class GetHttpSessionConfig extends ServerEndpointConfig.Configurator {
//
//    @Override
//    public void modifyHandshake(ServerEndpointConfig serverEndpointConfig, HandshakeRequest request, HandshakeResponse response)
//    {
//        //获取httpsession对象
//        HttpSession httpSession=(HttpSession) request.getHttpSession();
//        //保存
//        serverEndpointConfig.getUserProperties().put(HttpSession.class.getName(),httpSession);
//    }
//}
