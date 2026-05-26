
export interface CustomerDTO {
  id: string;
  name: string;
  email: string;
  password: string
}


export interface AuthModel {
  name: string;
  password: string;
}

export interface TokenModel {
  accessToken: string
}
