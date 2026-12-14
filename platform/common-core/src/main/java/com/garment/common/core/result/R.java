package com.garment.common.core.result;

import lombok.Data;
import java.io.Serializable;

/**
 * 统一响应包装
 */
@Data
public class R<T> implements Serializable {
    private int code;
    private String msg;
    private T data;
    private long timestamp;

    public R() { this.timestamp = System.currentTimeMillis(); }

    public R(int code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
        this.timestamp = System.currentTimeMillis();
    }

    public static <T> R<T> ok() { return new R<>(200, "success", null); }
    public static <T> R<T> ok(T data) { return new R<>(200, "success", data); }
    public static <T> R<T> ok(String msg, T data) { return new R<>(200, msg, data); }
    public static <T> R<T> fail() { return new R<>(500, "internal error", null); }
    public static <T> R<T> fail(String msg) { return new R<>(500, msg, null); }
    public static <T> R<T> fail(int code, String msg) { return new R<>(code, msg, null); }
}
