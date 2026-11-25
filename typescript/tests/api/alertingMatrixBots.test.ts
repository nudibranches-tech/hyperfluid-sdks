// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, MatrixBotBodySerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("alerting_matrix_bots.list_organization_alerting_matrix_bots", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"allow_unencrypted_rooms":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":{"phase":"unknown","relogin_pending":false,"relogin_required":true,"rooms":[{"room_id":"sample","state":"joined"}]},"updated_at":"2024-03-15T10:30:45.123+02:00","user_id":"sample"}]',
  });
  await client.alertingMatrixBots.listOrganizationAlertingMatrixBots(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots",
  ]);
});

test("alerting_matrix_bots.create_organization_alerting_matrix_bot", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allow_unencrypted_rooms":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":{"phase":"unknown","relogin_pending":false,"relogin_required":true,"rooms":[{"room_id":"sample","state":"joined"}]},"updated_at":"2024-03-15T10:30:45.123+02:00","user_id":"sample"}',
  });
  await client.alertingMatrixBots.createOrganizationAlertingMatrixBot(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    MatrixBotBodySerializer.parse(
      parseJson(
        '{"name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","user_id":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots",
  ]);
});

test("alerting_matrix_bots.retrieve_organization_alerting_matrix_bot", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allow_unencrypted_rooms":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":{"phase":"unknown","relogin_pending":false,"relogin_required":true,"rooms":[{"room_id":"sample","state":"joined"}]},"updated_at":"2024-03-15T10:30:45.123+02:00","user_id":"sample"}',
  });
  await client.alertingMatrixBots.retrieveOrganizationAlertingMatrixBot(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("alerting_matrix_bots.update_organization_alerting_matrix_bot", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allow_unencrypted_rooms":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":{"phase":"unknown","relogin_pending":false,"relogin_required":true,"rooms":[{"room_id":"sample","state":"joined"}]},"updated_at":"2024-03-15T10:30:45.123+02:00","user_id":"sample"}',
  });
  await client.alertingMatrixBots.updateOrganizationAlertingMatrixBot(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    MatrixBotBodySerializer.parse(
      parseJson(
        '{"name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","user_id":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("alerting_matrix_bots.delete_organization_alerting_matrix_bot", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.alertingMatrixBots.deleteOrganizationAlertingMatrixBot(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("alerting_matrix_bots.relogin_organization_alerting_matrix_bot", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allow_unencrypted_rooms":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":{"phase":"unknown","relogin_pending":false,"relogin_required":true,"rooms":[{"room_id":"sample","state":"joined"}]},"updated_at":"2024-03-15T10:30:45.123+02:00","user_id":"sample"}',
  });
  await client.alertingMatrixBots.reloginOrganizationAlertingMatrixBot(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6/relogin",
  ]);
});
