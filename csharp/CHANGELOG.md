# Changelog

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
