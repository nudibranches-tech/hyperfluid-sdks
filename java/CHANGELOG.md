# Changelog

## [0.9.0](https://github.com/nudibranches-tech/hyperfluid-sdks/compare/java/v0.8.0...java/v0.9.0) (2026-11-12)


### ⚠ BREAKING CHANGES

* **api:** update SDKs to Hyperfluid Console API 0.1.0 ([#26](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/26))
* **api:** `GET /api/v1/audit-logs`: added `subschema #7, subschema #21` to the `data/items/event` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/organizations/{organization_id}/identity-providers`: the response's body `type` changed from `array<object>` to `object` for status `200`
* **api:** `GET /api/v1/organizations/{organization_id}/identity-providers/{alias}`: the response property `client_id` became nullable for the status `200`
* **api:** `GET /api/v1/organizations/{organization_id}/identity-providers/{alias}`: the response property `client_id` became optional for the status `200`
* **api:** `GET /api/v1/orgs/{organization_id}/audit-log`: added `subschema #7, subschema #21` to the `data/items/event` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/orgs/{organization_id}/audit-log/live`: added `subschema #7, subschema #21` to the `data/items/event` response property `oneOf` list for the response status `200`
* **api:** `POST /api/v1/organizations/{organization_id}/identity-providers`: the response property `client_id` became nullable for the status `201`
* **api:** `POST /api/v1/organizations/{organization_id}/identity-providers`: the response property `client_id` became optional for the status `201`
* **api:** `POST /api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend`: removed the success response with the status `204`
* **api:** `POST /api/v1/organizations/{organization_id}/model-servings/{name}/decisions`: the `questions` request property `type` changed from `array<object>` to `object`
* **api:** 20 more breaking changes
* **api:** update the java SDK to Hyperfluid Console API 0.1.0 ([#19](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/19))
* **api:** `POST /api/v2/pipelines`: removed `subschema #2, subschema #8, subschema #9, subschema #11` from the request body `oneOf` list
* **api:** update the java SDK to Hyperfluid Console API 0.1.0 ([#9](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/9))

### Features

* **api:** `GET /api/v1/audit-logs`: added `subschema [#7](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/7), subschema [#21](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/21)` to the `data/items/event` response property `oneOf` list for the response status `200` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `GET /api/v1/organizations/{organization_id}/identity-providers/{alias}`: the response property `client_id` became nullable for the status `200` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `GET /api/v1/organizations/{organization_id}/identity-providers/{alias}`: the response property `client_id` became optional for the status `200` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `GET /api/v1/organizations/{organization_id}/identity-providers`: the response's body `type` changed from `array<object>` to `object` for status `200` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `GET /api/v1/orgs/{organization_id}/audit-log/live`: added `subschema [#7](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/7), subschema [#21](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/21)` to the `data/items/event` response property `oneOf` list for the response status `200` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `GET /api/v1/orgs/{organization_id}/audit-log`: added `subschema [#7](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/7), subschema [#21](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/21)` to the `data/items/event` response property `oneOf` list for the response status `200` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `POST /api/v1/organizations/{organization_id}/identity-providers`: the response property `client_id` became nullable for the status `201` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `POST /api/v1/organizations/{organization_id}/identity-providers`: the response property `client_id` became optional for the status `201` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `POST /api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend`: removed the success response with the status `204` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `POST /api/v1/organizations/{organization_id}/model-servings/{name}/decisions`: the `questions` request property `type` changed from `array<object>` to `object` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `POST /api/v2/pipelines`: removed `subschema [#2](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/2), subschema [#8](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/8), subschema [#9](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/9), subschema [#11](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/11)` from the request body `oneOf` list ([c4b4f18](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c4b4f18f350d63e23639a515ec68ebdcd3c2b32e))
* **api:** 20 more breaking changes ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** add `DELETE /api/dev/workstations/{id}/agent/file` ([c4b4f18](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c4b4f18f350d63e23639a515ec68ebdcd3c2b32e))
* **api:** add `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget`, `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget`, `GET /api/v1/organizations/{organization_id}/storage-budgets`, `GET /api/v1/organizations/{organization_id}/storage-limits`, `GET /api/v1/organizations/{organization_id}/volume-backends` and 1 more ([42c7358](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/42c735844b3c950fbb293bd55d8ff4d12047a753))
* **api:** add `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions`, `POST /api/v1/organizations/{organization_id}/identity-providers/saml-metadata`, `PUT /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** update `DELETE /api/dev/harbors/{harbor_id}/egress-allowlists/{name}`, `DELETE /api/dev/harbors/{harbor_id}/skill-registries/{registry_id}`, `DELETE /api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills/{skill_id}`, `DELETE /api/dev/workstations/{id}`, `DELETE /api/dev/workstations/{id}/agent/sessions/{sid}` and 2133 more ([c4b4f18](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c4b4f18f350d63e23639a515ec68ebdcd3c2b32e))
* **api:** update `DELETE /api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}`, `DELETE /api/v1/organizations/{organization_id}/identity-providers/{alias}`, `DELETE /api/v1/users/me/identity-providers/{alias}`, `GET /api/v1/audit-logs`, `GET /api/v1/invitations/{token}/identity-providers` and 24 more ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** update `GET /api/v1/config`, `GET /api/v1/harbors/{harbor_id}/data-docks`, `GET /api/v1/kafka-services/{kafka_service_id}`, `GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services`, `GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd` and 18 more ([42c7358](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/42c735844b3c950fbb293bd55d8ff4d12047a753))
* **api:** update SDKs to Hyperfluid Console API 0.1.0 ([#1](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/1)) ([33db543](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/33db54306a8932741fee1495ead614de8ff35900))
* **api:** update SDKs to Hyperfluid Console API 0.1.0 ([#25](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/25)) ([42c7358](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/42c735844b3c950fbb293bd55d8ff4d12047a753))
* **api:** update SDKs to Hyperfluid Console API 0.1.0 ([#26](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/26)) ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** update the java SDK to Hyperfluid Console API 0.1.0 ([#19](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/19)) ([c4b4f18](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c4b4f18f350d63e23639a515ec68ebdcd3c2b32e))
* **api:** update the java SDK to Hyperfluid Console API 0.1.0 ([#9](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/9)) ([cb7f67a](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/cb7f67a4f19a87766900d516b5f60f0badcba10b))

## [0.8.0](https://github.com/nudibranches-tech/hyperfluid-sdks/compare/java/v0.7.0...java/v0.8.0) (2026-11-12)


### ⚠ BREAKING CHANGES

* **api:** update SDKs to Hyperfluid Console API 0.1.0 ([#26](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/26))
* **api:** `GET /api/v1/audit-logs`: added `subschema #7, subschema #21` to the `data/items/event` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/organizations/{organization_id}/identity-providers`: the response's body `type` changed from `array<object>` to `object` for status `200`
* **api:** `GET /api/v1/organizations/{organization_id}/identity-providers/{alias}`: the response property `client_id` became nullable for the status `200`
* **api:** `GET /api/v1/organizations/{organization_id}/identity-providers/{alias}`: the response property `client_id` became optional for the status `200`
* **api:** `GET /api/v1/orgs/{organization_id}/audit-log`: added `subschema #7, subschema #21` to the `data/items/event` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/orgs/{organization_id}/audit-log/live`: added `subschema #7, subschema #21` to the `data/items/event` response property `oneOf` list for the response status `200`
* **api:** `POST /api/v1/organizations/{organization_id}/identity-providers`: the response property `client_id` became nullable for the status `201`
* **api:** `POST /api/v1/organizations/{organization_id}/identity-providers`: the response property `client_id` became optional for the status `201`
* **api:** `POST /api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend`: removed the success response with the status `204`
* **api:** `POST /api/v1/organizations/{organization_id}/model-servings/{name}/decisions`: the `questions` request property `type` changed from `array<object>` to `object`
* **api:** 20 more breaking changes

### Features

* **api:** `GET /api/v1/audit-logs`: added `subschema [#7](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/7), subschema [#21](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/21)` to the `data/items/event` response property `oneOf` list for the response status `200` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `GET /api/v1/organizations/{organization_id}/identity-providers/{alias}`: the response property `client_id` became nullable for the status `200` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `GET /api/v1/organizations/{organization_id}/identity-providers/{alias}`: the response property `client_id` became optional for the status `200` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `GET /api/v1/organizations/{organization_id}/identity-providers`: the response's body `type` changed from `array<object>` to `object` for status `200` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `GET /api/v1/orgs/{organization_id}/audit-log/live`: added `subschema [#7](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/7), subschema [#21](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/21)` to the `data/items/event` response property `oneOf` list for the response status `200` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `GET /api/v1/orgs/{organization_id}/audit-log`: added `subschema [#7](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/7), subschema [#21](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/21)` to the `data/items/event` response property `oneOf` list for the response status `200` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `POST /api/v1/organizations/{organization_id}/identity-providers`: the response property `client_id` became nullable for the status `201` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `POST /api/v1/organizations/{organization_id}/identity-providers`: the response property `client_id` became optional for the status `201` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `POST /api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend`: removed the success response with the status `204` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `POST /api/v1/organizations/{organization_id}/model-servings/{name}/decisions`: the `questions` request property `type` changed from `array<object>` to `object` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** 20 more breaking changes ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** add `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget`, `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget`, `GET /api/v1/organizations/{organization_id}/storage-budgets`, `GET /api/v1/organizations/{organization_id}/storage-limits`, `GET /api/v1/organizations/{organization_id}/volume-backends` and 1 more ([42c7358](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/42c735844b3c950fbb293bd55d8ff4d12047a753))
* **api:** add `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions`, `POST /api/v1/organizations/{organization_id}/identity-providers/saml-metadata`, `PUT /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** update `DELETE /api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}`, `DELETE /api/v1/organizations/{organization_id}/identity-providers/{alias}`, `DELETE /api/v1/users/me/identity-providers/{alias}`, `GET /api/v1/audit-logs`, `GET /api/v1/invitations/{token}/identity-providers` and 24 more ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** update `GET /api/v1/config`, `GET /api/v1/harbors/{harbor_id}/data-docks`, `GET /api/v1/kafka-services/{kafka_service_id}`, `GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services`, `GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd` and 18 more ([42c7358](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/42c735844b3c950fbb293bd55d8ff4d12047a753))
* **api:** update SDKs to Hyperfluid Console API 0.1.0 ([#25](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/25)) ([42c7358](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/42c735844b3c950fbb293bd55d8ff4d12047a753))
* **api:** update SDKs to Hyperfluid Console API 0.1.0 ([#26](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/26)) ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))

## [0.7.0](https://github.com/nudibranches-tech/hyperfluid-sdks/compare/java/v0.6.0...java/v0.7.0) (2026-11-10)


### ⚠ BREAKING CHANGES

* **api:** update the java SDK to Hyperfluid Console API 0.1.0 ([#19](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/19))
* **api:** `POST /api/v2/pipelines`: removed `subschema #2, subschema #8, subschema #9, subschema #11` from the request body `oneOf` list

### Features

* **api:** `POST /api/v2/pipelines`: removed `subschema [#2](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/2), subschema [#8](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/8), subschema [#9](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/9), subschema [#11](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/11)` from the request body `oneOf` list ([c4b4f18](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c4b4f18f350d63e23639a515ec68ebdcd3c2b32e))
* **api:** add `DELETE /api/dev/workstations/{id}/agent/file` ([c4b4f18](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c4b4f18f350d63e23639a515ec68ebdcd3c2b32e))
* **api:** update `DELETE /api/dev/harbors/{harbor_id}/egress-allowlists/{name}`, `DELETE /api/dev/harbors/{harbor_id}/skill-registries/{registry_id}`, `DELETE /api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills/{skill_id}`, `DELETE /api/dev/workstations/{id}`, `DELETE /api/dev/workstations/{id}/agent/sessions/{sid}` and 2133 more ([c4b4f18](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c4b4f18f350d63e23639a515ec68ebdcd3c2b32e))
* **api:** update the java SDK to Hyperfluid Console API 0.1.0 ([#19](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/19)) ([c4b4f18](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c4b4f18f350d63e23639a515ec68ebdcd3c2b32e))

## [0.6.0](https://github.com/nudibranches-tech/hyperfluid-sdks/compare/java/v0.5.0...java/v0.6.0) (2026-10-21)


### ⚠ BREAKING CHANGES

* **api:** update the java SDK to Hyperfluid Console API 0.1.0 ([#9](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/9))

### Features

* **api:** update the java SDK to Hyperfluid Console API 0.1.0 ([#9](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/9)) ([cb7f67a](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/cb7f67a4f19a87766900d516b5f60f0badcba10b))

## 0.5.0 (2026-10-20)


### Features

* **api:** update SDKs to Hyperfluid Console API 0.1.0 ([#1](https://github.com/nudibranches-tech/sdks/issues/1)) ([33db543](https://github.com/nudibranches-tech/sdks/commit/33db54306a8932741fee1495ead614de8ff35900))
