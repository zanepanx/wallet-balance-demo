# Wallet Balance Demo

一个使用 web3j 获取以太坊钱包余额的示例项目。

## 功能
- 查询指定钱包地址的 ETH 余额

## 使用方法
1. 修改 `WalletBalanceDemo.java` 里的 `YOUR_PROJECT_ID` 为你自己的 Infura API Key。
2. 在项目目录下运行：
   ```bash
   mvn package
   java -cp target/wallet-balance-demo-1.0-SNAPSHOT.jar com.example.wallet.WalletBalanceDemo
   ```

## 示例输出
```
Wallet: 0x742d35Cc6634C0532925a3b844Bc454e4438f44e
Balance: 12345.6789 ETH
```
