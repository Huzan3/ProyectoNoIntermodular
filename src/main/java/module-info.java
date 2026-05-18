module daw.code {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.postgresql.jdbc;

    opens daw.code to javafx.fxml;
    opens daw.code.controller to javafx.fxml;
    opens daw.code.models to javafx.base;

    exports daw.code;
    exports daw.code.controller;
    exports daw.code.models;
    exports daw.code.service;
    exports daw.code.dao;
    exports daw.code.dao.impl;
    exports daw.code.config;
    exports daw.code.exceptions;
    exports daw.code.utils;
}
