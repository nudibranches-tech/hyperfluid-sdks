// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn wake_app() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"awake":false}"#);
    client
        .yggdrasil()
        .wake_app(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/wake"]);
}

#[tokio::test]
async fn retrieve_home() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"can_change_settings":false,"can_create_team":true,"nodes":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","kind":"part","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","spec_version":-2147483648,"steward_required":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"products":[{"coverage":{"access_not_enforced":-123456789,"examples":-123456789,"failing":123456789,"not_tested":-2147483648,"passing":-2147483648,"rules_not_covered":-2147483648},"id":"00000000-0000-0000-0000-000000000000","name":"sample","needs_owner":true,"open_work":-123456789,"slug":"sample"}],"settings":{"preset":"organisation"},"suggest_solo":true,"teams":[{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample"}]}"#,
    );
    client
        .yggdrasil()
        .retrieve_home(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/home"]);
}

#[tokio::test]
async fn retrieve_inbox() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"items":[{"kind":"sign_off","mine":true,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","product_name":"sample","step":"stage","who":[{"kind":"group"}]}],"next":[{"kind":"failing","mine":true,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","product_name":"sample","step":"update_plan","who":[{"kind":"ai"}]}],"unread":[{"product_id":"00000000-0000-0000-0000-000000000000","product_name":"sample"}]}"#,
    );
    client
        .yggdrasil()
        .retrieve_inbox(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/inbox"]);
}

#[tokio::test]
async fn update_plan_task() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","doc":{"change_slug":"sample","data":[{"entity":"sample","node":"sample","op":"retype_field"}],"edges":[{"from":"sample","op":"add","to":"sample","type":"stores_in"}],"tasks":[{"key":"sample","kind":"migrate","node":"sample","title":"sample"}],"touched":[{"items":[{"key":"sample","op":"add"}],"layers":["code"],"node":"sample"}],"v":-2147483648},"hash":"sample","invariants":[{"findings":[{"message":"sample","node":"sample","refs":["sample"]}],"id":"I2","status":"pass"}],"notes":[{"about":["sample"],"id":"sample","source":"ai","text":"sample"}],"plan_id":"00000000-0000-0000-0000-000000000000","revision":123456789,"scope":"cross_boundary","source":"ai","stale":false,"tasks":[{"executor":{"kind":"human"},"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key":"sample","status":"cancelled"}]}"#,
    );
    client
        .yggdrasil()
        .update_plan_task(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateTaskRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/plan-tasks/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn retrieve_portfolio() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"apps":[{"changing":false,"health":{"state":"down"},"model_purposes":["sample"],"name":"sample","product_id":"00000000-0000-0000-0000-000000000000","slug":"sample","unread":false,"uses":["model"]}],"counts":{"changing":-123456789,"in_use":-123456789,"waiting_approval":-123456789}}"#,
    );
    client
        .yggdrasil()
        .retrieve_portfolio(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/portfolio"]);
}

#[tokio::test]
async fn retrieve_product_draft() {
    let (client, requests) = mock(200, Some("application/json"), r#"{}"#);
    client
        .yggdrasil()
        .retrieve_product_draft(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/product-draft"]);
}

#[tokio::test]
async fn update_product_draft() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","form":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"id":"00000000-0000-0000-0000-000000000000","name":"sample","saved_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client.yggdrasil().update_product_draft("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::SaveProductDraftRequest>(r#"{"form":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/product-draft"]);
}

#[tokio::test]
async fn delete_product_draft() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .yggdrasil()
        .delete_product_draft(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/product-draft"]);
}

#[tokio::test]
async fn retrieve_readiness() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"items":[{"blocking":false,"can_fix":false,"code":"sample","text":"sample"}],"ready":false}"#,
    );
    client
        .yggdrasil()
        .retrieve_readiness(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/readiness"]);
}

#[tokio::test]
async fn list_templates() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"id":"sample","name":"sample","parts":[{"health":"sample","kind":"job","name":"sample","port":-2147483648,"runtime":"sample"}],"sign_in":false}]"#,
    );
    client
        .yggdrasil()
        .list_templates(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/templates"]);
}
