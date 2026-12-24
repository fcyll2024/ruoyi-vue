package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.BizBook;

/**
 * 图书信息Service接口
 * 
 * @author ruoyi
 * @date 2026-12-24
 */
public interface IBizBookService 
{
    /**
     * 查询图书信息
     * 
     * @param bookId 图书信息主键
     * @return 图书信息
     */
    public BizBook selectBizBookByBookId(Long bookId);

    /**
     * 查询图书信息列表
     * 
     * @param bizBook 图书信息
     * @return 图书信息集合
     */
    public List<BizBook> selectBizBookList(BizBook bizBook);

    /**
     * 新增图书信息
     * 
     * @param bizBook 图书信息
     * @return 结果
     */
    public int insertBizBook(BizBook bizBook);

    /**
     * 修改图书信息
     * 
     * @param bizBook 图书信息
     * @return 结果
     */
    public int updateBizBook(BizBook bizBook);

    /**
     * 批量删除图书信息
     * 
     * @param bookIds 需要删除的图书信息主键集合
     * @return 结果
     */
    public int deleteBizBookByBookIds(Long[] bookIds);

    /**
     * 删除图书信息信息
     * 
     * @param bookId 图书信息主键
     * @return 结果
     */
    public int deleteBizBookByBookId(Long bookId);
}
