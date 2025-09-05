package org.example.module3_final_test.dao;

import org.example.module3_final_test.model.MatBang;
import java.util.List;

public interface MatBangDAO {
    boolean insert(MatBang mb) throws Exception;
    boolean existsById(String maMb) throws Exception;
    List<MatBang> findAllSortedByDienTichAsc(String loai, Integer tang, Long maxGia) throws Exception;
    boolean deleteById(String maMb) throws Exception;
}