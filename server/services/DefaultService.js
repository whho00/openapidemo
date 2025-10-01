/* eslint-disable no-unused-vars */
const Service = require('./Service');

/**
* Get all payments
*
* returns List
* */
const paymentsGET = () => new Promise(
  async (resolve, reject) => {
    try {
      resolve(Service.successResponse({
      }));
    } catch (e) {
      reject(Service.rejectResponse(
        e.message || 'Invalid input',
        e.status || 405,
      ));
    }
  },
);
/**
* Create a new payment
*
* paymentsPostRequest PaymentsPostRequest 
* no response value expected for this operation
* */
const paymentsPOST = ({ paymentsPostRequest }) => new Promise(
  async (resolve, reject) => {
    try {
      resolve(Service.successResponse({
        paymentsPostRequest,
      }));
    } catch (e) {
      reject(Service.rejectResponse(
        e.message || 'Invalid input',
        e.status || 405,
      ));
    }
  },
);

module.exports = {
  paymentsGET,
  paymentsPOST,
};
