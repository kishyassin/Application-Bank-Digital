import {OperationModel} from './operation.model';
export interface AccountHistoryModel {
  accountId: string;
  balance: number;
  currentPage: number;
  totalPages: number;
  pageSize: number;
  operationDTOList: OperationModel[];
}


export interface CustomerAccountModel {
  id: string;
  createdAt: string;
  balance: number;
  accStatus: string;
  currency: string;
  type: string;
}
