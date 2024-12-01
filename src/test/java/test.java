import cn.hutool.core.util.StrUtil;

public class test {
    public static void main(String[] args) {
        String s1 = "https://multimedia.nt.qq.com.cn/download?appid=1407&fileid=CgoyOTk4ODEzODgyEhTBI8A8LIIjR4FfNv0PZIVpqZRtRBjbnR4g_wooyeflrZfbiAMyBHByb2RQgL2jAQ&spec=0&rkey=CAISKKSBekjVG1fMulc3RkefBIinIRxUsV4Rm2vbsYWUrmc47rDSf5TNtfU";
        String s2 = "https://multimedia.nt.qq.com.cn/download?appid=1407&fileid=CgoyOTk4ODEzODgyEhQjE50fnPafD9JDEcTY2zR_dUgKbhj7i04g_woo8rHd65fbiAMyBHByb2RQgL2jAQ&spec=0&rkey=CAISKKSBekjVG1fMulc3RkefBIinIRxUsV4Rm2vbsYWUrmc47rDSf5TNtfU";

        System.out.println(StrUtil.similar(s1, s2));
    }
}
