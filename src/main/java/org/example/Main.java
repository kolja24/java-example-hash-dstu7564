package org.example;

import org.bouncycastle.crypto.digests.DSTU7564Digest;
import org.bouncycastle.util.encoders.Hex;

import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
        String hashActual = "de50349d679c55142b182df0145d0b6ef6ef9879fb79b23d5d598ceb2e50643a";

        String data = "1234567890";
        byte[] dataBytes = data.getBytes(StandardCharsets.UTF_8);
        byte[] hash = new byte[32];

        DSTU7564Digest digest = new DSTU7564Digest(256);
        digest.update(dataBytes, 0, dataBytes.length);
        digest.doFinal(hash, 0);

        String hashHex = Hex.toHexString(hash);
        System.out.println("DSTU7564: " + hashHex);

        if (hashHex.equals(hashActual)) {
            System.out.println("Hashes are equal");
        }
    }
}
