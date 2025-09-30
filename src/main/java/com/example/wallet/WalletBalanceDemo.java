package com.example.wallet;

import java.io.IOException;
import java.math.BigDecimal;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.http.HttpService;
import org.web3j.protocol.core.methods.response.EthGetBalance;
import org.web3j.utils.Convert;

public class WalletBalanceDemo {
    public static void main(String[] args) throws IOException {
        // 连接以太坊节点（可以用 Infura 的免费节点）
        String infuraUrl = "https://mainnet.infura.io/v3/YOUR_PROJECT_ID";
        Web3j web3 = Web3j.build(new HttpService(infuraUrl));

        String address = "0x742d35Cc6634C0532925a3b844Bc454e4438f44e"; // 示例地址
        EthGetBalance balanceResponse = web3.ethGetBalance(address, org.web3j.protocol.core.DefaultBlockParameterName.LATEST).send();

        BigDecimal balanceInEth = Convert.fromWei(balanceResponse.getBalance().toString(), Convert.Unit.ETHER);
        System.out.println("Wallet: " + address);
        System.out.println("Balance: " + balanceInEth + " ETH");
    }
}
