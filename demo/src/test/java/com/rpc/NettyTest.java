package com.rpc;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.CompositeByteBuf;
import io.netty.buffer.Unpooled;
import org.junit.Test;


public class NettyTest {

    @Test
    public void testCompositeByteBuf(){
        ByteBuf header = Unpooled.buffer();
        ByteBuf body = Unpooled.buffer();

        CompositeByteBuf httpBuf = Unpooled.compositeBuffer();
        // 这一步，不需要进行header和body的额外复制，httpBuf只是持有了header和body的引用
        // 接下来就可以正常操作完整httpBuf了
        httpBuf.addComponents(header,body);
    }


    @Test
    public void testSlice(){
        byte[] buf = new byte[1024];
        byte[] buf2 = new byte[1024];
        ByteBuf byteBuf = Unpooled.wrappedBuffer(buf,buf2);

        //同样可以将一个bytebuff 分割成多个 使用共享地址  而非拷贝
        //
        ByteBuf buf1 = byteBuf.slice(1,5);
        ByteBuf buf3 = byteBuf.slice(6,15);
    }
}
