package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BizBookMapper;
import com.ruoyi.system.domain.BizBook;
import com.ruoyi.system.service.IBizBookService;

/**
 * 图书信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-12-24
 */
@Service
public class BizBookServiceImpl implements IBizBookService 
{
    @Autowired
    private BizBookMapper bizBookMapper;

    /**
     * 查询图书信息
     * 
     * @param bookId 图书信息主键
     * @return 图书信息
     */
    @Override
    public BizBook selectBizBookByBookId(Long bookId)
    {
        return bizBookMapper.selectBizBookByBookId(bookId);
    }

    /**
     * 查询图书信息列表
     * 
     * @param bizBook 图书信息
     * @return 图书信息
     */
    @Override
    public List<BizBook> selectBizBookList(BizBook bizBook)
    {
        return bizBookMapper.selectBizBookList(bizBook);
    }

    /**
     * 新增图书信息
     * 
     * @param bizBook 图书信息
     * @return 结果
     */
    @Override
    public int insertBizBook(BizBook bizBook)
    {
        bizBook.setCreateTime(DateUtils.getNowDate());
        return bizBookMapper.insertBizBook(bizBook);
    }

    /**
     * 修改图书信息
     * 
     * @param bizBook 图书信息
     * @return 结果
     */
    @Override
    public int updateBizBook(BizBook bizBook)
    {
        bizBook.setUpdateTime(DateUtils.getNowDate());
        return bizBookMapper.updateBizBook(bizBook);
    }

    /**
     * 批量删除图书信息
     * 
     * @param bookIds 需要删除的图书信息主键
     * @return 结果
     */
    @Override
    public int deleteBizBookByBookIds(Long[] bookIds)
    {
        return bizBookMapper.deleteBizBookByBookIds(bookIds);
    }

    /**
     * 删除图书信息信息
     * 
     * @param bookId 图书信息主键
     * @return 结果
     */
    @Override
    public int deleteBizBookByBookId(Long bookId)
    {
        return bizBookMapper.deleteBizBookByBookId(bookId);
    }
}
