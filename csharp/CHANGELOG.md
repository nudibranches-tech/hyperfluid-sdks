# Changelog

## [0.8.0](https://github.com/nudibranches-tech/hyperfluid-sdks/compare/csharp/v0.7.0...csharp/v0.8.0) (2026-11-12)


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
* **api:** update the csharp SDK to Hyperfluid Console API 0.1.0 ([#23](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/23))
* **api:** `POST /api/v2/pipelines`: removed `subschema #2, subschema #8, subschema #9, subschema #11` from the request body `oneOf` list
* **api:** update the csharp SDK to Hyperfluid Console API 0.1.0 ([#12](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/12))
* **api:** `DELETE /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`: api path removed without deprecation
* **api:** `GET /api/v1/audit-logs`: added `subschema #16` to the `data/items/event` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/audit-logs`: added `subschema #17` to the `data/items/event` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/audit-logs`: added `subschema #18, subschema #19` to the `data/items/event` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/data-containers/{data_container_id}/optimize/history`: the response's body `type` changed from `array<object>` to `object` for status `200`
* **api:** `GET /api/v1/organizations/{organization_id}/dagsters/{instance_id}`: api path removed without deprecation
* **api:** `GET /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`: api path removed without deprecation
* **api:** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters`: api path removed without deprecation
* **api:** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads/{namespace}/{kind}/{name}`: removed the enum value `Dagster` from the `path` request parameter `kind`
* **api:** `GET /api/v1/organizations/{organization_id}/overview`: removed the required property `dagster` from the response with the `200` status
* **api:** 15 more breaking changes
* **api:** update the csharp SDK to Hyperfluid Console API 0.1.0 ([#10](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/10))
* **api:** `GET /.well-known/terraform.json`: api path removed without deprecation
* **api:** `GET /api/v1/audit-logs`: removed the required property `data/items/user/created_at` from the response with the `200` status
* **api:** `GET /api/v1/audit-logs`: removed the required property `meta` from the response with the `200` status
* **api:** `GET /api/v1/newsletter/unsubscribe/{token}`: api path removed without deprecation
* **api:** `GET /api/v1/organizations`: the endpoint scheme security `shared_secret` was removed from the API
* **api:** `GET /api/v1/organizations/{organization_id}`: the endpoint scheme security `shared_secret` was removed from the API
* **api:** `GET /api/v1/organizations/{organization_id}/harbors`: the endpoint scheme security `shared_secret` was removed from the API
* **api:** `GET /api/v1/orgs/{organization_id}/audit-log`: removed the required property `meta` from the response with the `200` status
* **api:** `GET /api/v1/orgs/{organization_id}/audit-log/live`: removed the required property `data/items/user/created_at` from the response with the `200` status
* **api:** `GET /api/v1/refs/count`: api removed without deprecation
* **api:** 24 more breaking changes

### Features

* **api:** `DELETE /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`: api path removed without deprecation ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `GET /.well-known/terraform.json`: api path removed without deprecation ([3346636](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** `GET /api/v1/audit-logs`: added `subschema [#16](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/16)` to the `data/items/event` response property `oneOf` list for the response status `200` ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `GET /api/v1/audit-logs`: added `subschema [#17](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/17)` to the `data/items/event` response property `oneOf` list for the response status `200` ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `GET /api/v1/audit-logs`: added `subschema [#18](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/18), subschema [#19](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/19)` to the `data/items/event` response property `oneOf` list for the response status `200` ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `GET /api/v1/audit-logs`: added `subschema [#7](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/7), subschema [#21](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/21)` to the `data/items/event` response property `oneOf` list for the response status `200` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `GET /api/v1/audit-logs`: removed the required property `data/items/user/created_at` from the response with the `200` status ([3346636](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** `GET /api/v1/audit-logs`: removed the required property `meta` from the response with the `200` status ([3346636](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** `GET /api/v1/data-containers/{data_container_id}/optimize/history`: the response's body `type` changed from `array<object>` to `object` for status `200` ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `GET /api/v1/newsletter/unsubscribe/{token}`: api path removed without deprecation ([3346636](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** `GET /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`: api path removed without deprecation ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `GET /api/v1/organizations/{organization_id}/dagsters/{instance_id}`: api path removed without deprecation ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters`: api path removed without deprecation ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads/{namespace}/{kind}/{name}`: removed the enum value `Dagster` from the `path` request parameter `kind` ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `GET /api/v1/organizations/{organization_id}/harbors`: the endpoint scheme security `shared_secret` was removed from the API ([3346636](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** `GET /api/v1/organizations/{organization_id}/identity-providers/{alias}`: the response property `client_id` became nullable for the status `200` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `GET /api/v1/organizations/{organization_id}/identity-providers/{alias}`: the response property `client_id` became optional for the status `200` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `GET /api/v1/organizations/{organization_id}/identity-providers`: the response's body `type` changed from `array<object>` to `object` for status `200` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `GET /api/v1/organizations/{organization_id}/overview`: removed the required property `dagster` from the response with the `200` status ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `GET /api/v1/organizations/{organization_id}`: the endpoint scheme security `shared_secret` was removed from the API ([3346636](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** `GET /api/v1/organizations`: the endpoint scheme security `shared_secret` was removed from the API ([3346636](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** `GET /api/v1/orgs/{organization_id}/audit-log/live`: added `subschema [#7](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/7), subschema [#21](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/21)` to the `data/items/event` response property `oneOf` list for the response status `200` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `GET /api/v1/orgs/{organization_id}/audit-log/live`: removed the required property `data/items/user/created_at` from the response with the `200` status ([3346636](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** `GET /api/v1/orgs/{organization_id}/audit-log`: added `subschema [#7](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/7), subschema [#21](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/21)` to the `data/items/event` response property `oneOf` list for the response status `200` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `GET /api/v1/orgs/{organization_id}/audit-log`: removed the required property `meta` from the response with the `200` status ([3346636](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** `GET /api/v1/refs/count`: api removed without deprecation ([3346636](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** `POST /api/v1/organizations/{organization_id}/identity-providers`: the response property `client_id` became nullable for the status `201` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `POST /api/v1/organizations/{organization_id}/identity-providers`: the response property `client_id` became optional for the status `201` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `POST /api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend`: removed the success response with the status `204` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `POST /api/v1/organizations/{organization_id}/model-servings/{name}/decisions`: the `questions` request property `type` changed from `array<object>` to `object` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** `POST /api/v2/pipelines`: removed `subschema [#2](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/2), subschema [#8](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/8), subschema [#9](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/9), subschema [#11](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/11)` from the request body `oneOf` list ([02980cd](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/02980cd1dc371cccbb98912994bb54ddd1fa73ec))
* **api:** 15 more breaking changes ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** 20 more breaking changes ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** 24 more breaking changes ([3346636](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** add `DELETE /api/dev/workstations/{id}/agent/file` ([02980cd](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/02980cd1dc371cccbb98912994bb54ddd1fa73ec))
* **api:** add `DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/prefix` ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** add `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget`, `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget`, `GET /api/v1/organizations/{organization_id}/storage-budgets`, `GET /api/v1/organizations/{organization_id}/storage-limits`, `GET /api/v1/organizations/{organization_id}/volume-backends` and 1 more ([42c7358](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/42c735844b3c950fbb293bd55d8ff4d12047a753))
* **api:** add `DELETE /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}`, `DELETE /api/v1/roles/{role_id}`, `DELETE /api/v1/users/me/identity-providers/{alias}`, `DELETE /api/v1/users/me/sessions`, `DELETE /api/v1/users/me/sessions/{session_id}` and 9 more ([2bfd5b5](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/2bfd5b50d9024d1bdeef523541ef53c539fcc288))
* **api:** add `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions`, `POST /api/v1/organizations/{organization_id}/identity-providers/saml-metadata`, `PUT /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions` ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** add `GET /api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/container-apps/usage`, `POST /api/v1/refs/count` ([3346636](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** update `DELETE /api/dev/harbors/{harbor_id}/egress-allowlists/{name}`, `DELETE /api/dev/harbors/{harbor_id}/skill-registries/{registry_id}`, `DELETE /api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills/{skill_id}`, `DELETE /api/dev/workstations/{id}`, `DELETE /api/dev/workstations/{id}/agent/sessions/{sid}` and 2019 more ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** update `DELETE /api/dev/harbors/{harbor_id}/egress-allowlists/{name}`, `DELETE /api/dev/harbors/{harbor_id}/skill-registries/{registry_id}`, `DELETE /api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills/{skill_id}`, `DELETE /api/dev/workstations/{id}`, `DELETE /api/dev/workstations/{id}/agent/sessions/{sid}` and 2111 more ([02980cd](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/02980cd1dc371cccbb98912994bb54ddd1fa73ec))
* **api:** update `DELETE /api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}`, `DELETE /api/v1/organizations/{organization_id}/identity-providers/{alias}`, `DELETE /api/v1/users/me/identity-providers/{alias}`, `GET /api/v1/audit-logs`, `GET /api/v1/invitations/{token}/identity-providers` and 24 more ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** update `DELETE /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}`, `GET /api/v1/audit-logs`, `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}`, `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps`, `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads` and 24 more ([3346636](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** update `GET /api/v1/config`, `GET /api/v1/harbors/{harbor_id}/data-docks`, `GET /api/v1/kafka-services/{kafka_service_id}`, `GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services`, `GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd` and 18 more ([42c7358](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/42c735844b3c950fbb293bd55d8ff4d12047a753))
* **api:** update SDKs to Hyperfluid Console API 0.1.0 ([#1](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/1)) ([33db543](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/33db54306a8932741fee1495ead614de8ff35900))
* **api:** update SDKs to Hyperfluid Console API 0.1.0 ([#25](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/25)) ([42c7358](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/42c735844b3c950fbb293bd55d8ff4d12047a753))
* **api:** update SDKs to Hyperfluid Console API 0.1.0 ([#26](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/26)) ([c587a3f](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/c587a3f763a486bc160163774d582bf338dc3660))
* **api:** update the csharp SDK to Hyperfluid Console API 0.1.0 ([#10](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/10)) ([3346636](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** update the csharp SDK to Hyperfluid Console API 0.1.0 ([#12](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/12)) ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** update the csharp SDK to Hyperfluid Console API 0.1.0 ([#22](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/22)) ([2bfd5b5](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/2bfd5b50d9024d1bdeef523541ef53c539fcc288))
* **api:** update the csharp SDK to Hyperfluid Console API 0.1.0 ([#23](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/23)) ([02980cd](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/02980cd1dc371cccbb98912994bb54ddd1fa73ec))

## [0.7.0](https://github.com/nudibranches-tech/hyperfluid-sdks/compare/csharp/v0.6.0...csharp/v0.7.0) (2026-11-12)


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

## [0.6.0](https://github.com/nudibranches-tech/hyperfluid-sdks/compare/csharp/v0.5.0...csharp/v0.6.0) (2026-11-10)


### ⚠ BREAKING CHANGES

* **api:** update the csharp SDK to Hyperfluid Console API 0.1.0 ([#23](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/23))
* **api:** `POST /api/v2/pipelines`: removed `subschema #2, subschema #8, subschema #9, subschema #11` from the request body `oneOf` list
* **api:** update the csharp SDK to Hyperfluid Console API 0.1.0 ([#12](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/12))
* **api:** `DELETE /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`: api path removed without deprecation
* **api:** `GET /api/v1/audit-logs`: added `subschema #16` to the `data/items/event` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/audit-logs`: added `subschema #17` to the `data/items/event` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/audit-logs`: added `subschema #18, subschema #19` to the `data/items/event` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/data-containers/{data_container_id}/optimize/history`: the response's body `type` changed from `array<object>` to `object` for status `200`
* **api:** `GET /api/v1/organizations/{organization_id}/dagsters/{instance_id}`: api path removed without deprecation
* **api:** `GET /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`: api path removed without deprecation
* **api:** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters`: api path removed without deprecation
* **api:** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads/{namespace}/{kind}/{name}`: removed the enum value `Dagster` from the `path` request parameter `kind`
* **api:** `GET /api/v1/organizations/{organization_id}/overview`: removed the required property `dagster` from the response with the `200` status
* **api:** 15 more breaking changes

### Features

* **api:** `DELETE /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`: api path removed without deprecation ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `GET /api/v1/audit-logs`: added `subschema [#16](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/16)` to the `data/items/event` response property `oneOf` list for the response status `200` ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `GET /api/v1/audit-logs`: added `subschema [#17](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/17)` to the `data/items/event` response property `oneOf` list for the response status `200` ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `GET /api/v1/audit-logs`: added `subschema [#18](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/18), subschema [#19](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/19)` to the `data/items/event` response property `oneOf` list for the response status `200` ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `GET /api/v1/data-containers/{data_container_id}/optimize/history`: the response's body `type` changed from `array<object>` to `object` for status `200` ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `GET /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`: api path removed without deprecation ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `GET /api/v1/organizations/{organization_id}/dagsters/{instance_id}`: api path removed without deprecation ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters`: api path removed without deprecation ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads/{namespace}/{kind}/{name}`: removed the enum value `Dagster` from the `path` request parameter `kind` ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `GET /api/v1/organizations/{organization_id}/overview`: removed the required property `dagster` from the response with the `200` status ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** `POST /api/v2/pipelines`: removed `subschema [#2](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/2), subschema [#8](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/8), subschema [#9](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/9), subschema [#11](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/11)` from the request body `oneOf` list ([02980cd](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/02980cd1dc371cccbb98912994bb54ddd1fa73ec))
* **api:** 15 more breaking changes ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** add `DELETE /api/dev/workstations/{id}/agent/file` ([02980cd](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/02980cd1dc371cccbb98912994bb54ddd1fa73ec))
* **api:** add `DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/prefix` ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** add `DELETE /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}`, `DELETE /api/v1/roles/{role_id}`, `DELETE /api/v1/users/me/identity-providers/{alias}`, `DELETE /api/v1/users/me/sessions`, `DELETE /api/v1/users/me/sessions/{session_id}` and 9 more ([2bfd5b5](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/2bfd5b50d9024d1bdeef523541ef53c539fcc288))
* **api:** update `DELETE /api/dev/harbors/{harbor_id}/egress-allowlists/{name}`, `DELETE /api/dev/harbors/{harbor_id}/skill-registries/{registry_id}`, `DELETE /api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills/{skill_id}`, `DELETE /api/dev/workstations/{id}`, `DELETE /api/dev/workstations/{id}/agent/sessions/{sid}` and 2019 more ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** update `DELETE /api/dev/harbors/{harbor_id}/egress-allowlists/{name}`, `DELETE /api/dev/harbors/{harbor_id}/skill-registries/{registry_id}`, `DELETE /api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills/{skill_id}`, `DELETE /api/dev/workstations/{id}`, `DELETE /api/dev/workstations/{id}/agent/sessions/{sid}` and 2111 more ([02980cd](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/02980cd1dc371cccbb98912994bb54ddd1fa73ec))
* **api:** update the csharp SDK to Hyperfluid Console API 0.1.0 ([#12](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/12)) ([67f5f07](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/67f5f07994752863c263305751dfe8bb13c10895))
* **api:** update the csharp SDK to Hyperfluid Console API 0.1.0 ([#22](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/22)) ([2bfd5b5](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/2bfd5b50d9024d1bdeef523541ef53c539fcc288))
* **api:** update the csharp SDK to Hyperfluid Console API 0.1.0 ([#23](https://github.com/nudibranches-tech/hyperfluid-sdks/issues/23)) ([02980cd](https://github.com/nudibranches-tech/hyperfluid-sdks/commit/02980cd1dc371cccbb98912994bb54ddd1fa73ec))

## 0.5.0 (2026-10-20)


### ⚠ BREAKING CHANGES

* **api:** update the csharp SDK to Hyperfluid Console API 0.1.0 ([#10](https://github.com/nudibranches-tech/sdks/issues/10))
* **api:** `GET /.well-known/terraform.json`: api path removed without deprecation
* **api:** `GET /api/v1/audit-logs`: removed the required property `data/items/user/created_at` from the response with the `200` status
* **api:** `GET /api/v1/audit-logs`: removed the required property `meta` from the response with the `200` status
* **api:** `GET /api/v1/newsletter/unsubscribe/{token}`: api path removed without deprecation
* **api:** `GET /api/v1/organizations`: the endpoint scheme security `shared_secret` was removed from the API
* **api:** `GET /api/v1/organizations/{organization_id}`: the endpoint scheme security `shared_secret` was removed from the API
* **api:** `GET /api/v1/organizations/{organization_id}/harbors`: the endpoint scheme security `shared_secret` was removed from the API
* **api:** `GET /api/v1/orgs/{organization_id}/audit-log`: removed the required property `meta` from the response with the `200` status
* **api:** `GET /api/v1/orgs/{organization_id}/audit-log/live`: removed the required property `data/items/user/created_at` from the response with the `200` status
* **api:** `GET /api/v1/refs/count`: api removed without deprecation
* **api:** 24 more breaking changes

### Features

* **api:** `GET /.well-known/terraform.json`: api path removed without deprecation ([3346636](https://github.com/nudibranches-tech/sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** `GET /api/v1/audit-logs`: removed the required property `data/items/user/created_at` from the response with the `200` status ([3346636](https://github.com/nudibranches-tech/sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** `GET /api/v1/audit-logs`: removed the required property `meta` from the response with the `200` status ([3346636](https://github.com/nudibranches-tech/sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** `GET /api/v1/newsletter/unsubscribe/{token}`: api path removed without deprecation ([3346636](https://github.com/nudibranches-tech/sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** `GET /api/v1/organizations/{organization_id}/harbors`: the endpoint scheme security `shared_secret` was removed from the API ([3346636](https://github.com/nudibranches-tech/sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** `GET /api/v1/organizations/{organization_id}`: the endpoint scheme security `shared_secret` was removed from the API ([3346636](https://github.com/nudibranches-tech/sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** `GET /api/v1/organizations`: the endpoint scheme security `shared_secret` was removed from the API ([3346636](https://github.com/nudibranches-tech/sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** `GET /api/v1/orgs/{organization_id}/audit-log/live`: removed the required property `data/items/user/created_at` from the response with the `200` status ([3346636](https://github.com/nudibranches-tech/sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** `GET /api/v1/orgs/{organization_id}/audit-log`: removed the required property `meta` from the response with the `200` status ([3346636](https://github.com/nudibranches-tech/sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** `GET /api/v1/refs/count`: api removed without deprecation ([3346636](https://github.com/nudibranches-tech/sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** 24 more breaking changes ([3346636](https://github.com/nudibranches-tech/sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** add `GET /api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/container-apps/usage`, `POST /api/v1/refs/count` ([3346636](https://github.com/nudibranches-tech/sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** update `DELETE /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}`, `GET /api/v1/audit-logs`, `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}`, `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps`, `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads` and 24 more ([3346636](https://github.com/nudibranches-tech/sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
* **api:** update SDKs to Hyperfluid Console API 0.1.0 ([#1](https://github.com/nudibranches-tech/sdks/issues/1)) ([33db543](https://github.com/nudibranches-tech/sdks/commit/33db54306a8932741fee1495ead614de8ff35900))
* **api:** update the csharp SDK to Hyperfluid Console API 0.1.0 ([#10](https://github.com/nudibranches-tech/sdks/issues/10)) ([3346636](https://github.com/nudibranches-tech/sdks/commit/3346636fb60a3678629ae3b878eb243c817695a8))
