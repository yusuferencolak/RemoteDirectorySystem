namespace java com.rds.service
namespace py rds_client.service

exception IOError {
  1:i32 errorCode;
  2:string message;
}

service DirectoryService {
  list<string> listDirectory(1:string path) throws (1:IOError io_error);
}