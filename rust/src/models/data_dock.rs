// this file is @generated
use super::{
    data_dock_kind::DataDockKind, data_dock_status::DataDockStatus, trino_metadata::TrinoMetadata,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DataDock {
    pub catalog: Option<TrinoMetadata>,

    pub description: String,

    pub harbor_id: uuid::Uuid,

    pub host: String,

    pub id: uuid::Uuid,

    /// internal_host and internal_port composes the address to reach the data dock from inside the cluster.
    /// This is mainly used for introspection
    pub internal_host: Option<String>,

    pub internal_port: Option<i32>,

    pub kind: DataDockKind,

    /// JWT `sub` of the dock's maintenance service account — the identity
    /// Iceberg table maintenance authenticates as, and nothing else does.
    ///
    /// The `sub` rather than the client id because that is what Trino makes the
    /// principal, so it is what OPA matches on `input.context.identity.user`
    /// and what a resource-group selector on `user` can name. `None` until the
    /// operator has reconciled the dock since the identity was introduced.
    pub maintenance_identity_subject: Option<String>,

    pub name: String,

    pub opa_uri: Option<String>,

    /// JWT `sub` of the dock's `<dock>-trino-oauth-sa`, written by the operator.
    pub operator_identity_subject: Option<String>,

    /// This is i16 to match the sqlx type for port but this should never be negative (constraints are already in place in the db)
    pub port: i32,

    pub refresh_interval: i32,

    pub refreshed_at: Option<chrono::DateTime<chrono::Utc>>,

    pub service_account_id: String,

    pub service_account_secret: String,

    pub slug: String,

    pub status: DataDockStatus,

    /// token issuer endpoint is the url to get
    /// the token related to the service account
    pub token_issuer_endpoint: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDock {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        description: impl Into<String>,
        harbor_id: uuid::Uuid,
        host: impl Into<String>,
        id: uuid::Uuid,
        kind: impl Into<DataDockKind>,
        name: impl Into<String>,
        port: i32,
        refresh_interval: i32,
        service_account_id: impl Into<String>,
        service_account_secret: impl Into<String>,
        slug: impl Into<String>,
        status: impl Into<DataDockStatus>,
        token_issuer_endpoint: impl Into<String>,
    ) -> Self {
        Self {
            catalog: None,
            description: description.into(),
            harbor_id,
            host: host.into(),
            id,
            internal_host: None,
            internal_port: None,
            kind: kind.into(),
            maintenance_identity_subject: None,
            name: name.into(),
            opa_uri: None,
            operator_identity_subject: None,
            port,
            refresh_interval,
            refreshed_at: None,
            service_account_id: service_account_id.into(),
            service_account_secret: service_account_secret.into(),
            slug: slug.into(),
            status: status.into(),
            token_issuer_endpoint: token_issuer_endpoint.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DataDock {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("catalog")?;
        let field_1 = fields.required("description")?;
        let field_2 = fields.required("harbor_id")?;
        let field_3 = fields.required("host")?;
        let field_4 = fields.required("id")?;
        let field_5 = fields.optional("internal_host")?;
        let field_6 = fields.optional("internal_port")?;
        let field_7 = fields.required("kind")?;
        let field_8 = fields.optional("maintenance_identity_subject")?;
        let field_9 = fields.required("name")?;
        let field_10 = fields.optional("opa_uri")?;
        let field_11 = fields.optional("operator_identity_subject")?;
        let field_12 = fields.required("port")?;
        let field_13 = fields.required("refresh_interval")?;
        let field_14 = fields.optional("refreshed_at")?;
        let field_15 = fields.required("service_account_id")?;
        let field_16 = fields.required("service_account_secret")?;
        let field_17 = fields.required("slug")?;
        let field_18 = fields.required("status")?;
        let field_19 = fields.required("token_issuer_endpoint")?;
        let rest = fields.rest()?;
        Ok(Self {
            catalog: field_0,
            description: field_1,
            harbor_id: field_2,
            host: field_3,
            id: field_4,
            internal_host: field_5,
            internal_port: field_6,
            kind: field_7,
            maintenance_identity_subject: field_8,
            name: field_9,
            opa_uri: field_10,
            operator_identity_subject: field_11,
            port: field_12,
            refresh_interval: field_13,
            refreshed_at: field_14,
            service_account_id: field_15,
            service_account_secret: field_16,
            slug: field_17,
            status: field_18,
            token_issuer_endpoint: field_19,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DataDock {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "catalog", &self.catalog)?;
        out.put("description", &self.description)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("host", &self.host)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "internal_host", &self.internal_host)?;
        crate::models::codec::put_some(out, "internal_port", &self.internal_port)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(
            out,
            "maintenance_identity_subject",
            &self.maintenance_identity_subject,
        )?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "opa_uri", &self.opa_uri)?;
        crate::models::codec::put_some(
            out,
            "operator_identity_subject",
            &self.operator_identity_subject,
        )?;
        out.put("port", &self.port)?;
        out.put("refresh_interval", &self.refresh_interval)?;
        crate::models::codec::put_some(out, "refreshed_at", &self.refreshed_at)?;
        out.put("service_account_id", &self.service_account_id)?;
        out.put("service_account_secret", &self.service_account_secret)?;
        out.put("slug", &self.slug)?;
        out.put("status", &self.status)?;
        out.put("token_issuer_endpoint", &self.token_issuer_endpoint)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DataDock {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DataDock {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
