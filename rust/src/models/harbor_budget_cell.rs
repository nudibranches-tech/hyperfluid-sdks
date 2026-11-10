// this file is @generated
use super::{
    quota_status::QuotaStatus, storage_limit_scope::StorageLimitScope,
    volume_product::VolumeProduct,
};

/// One harbor budget cell, with the organization's limit at the same level.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HarborBudgetCell {
    pub backend: Option<String>,

    /// The budget, GiB, `-1` = unlimited.
    pub budget: i64,

    /// The organization's limit is the tighter one, so it clips the budget
    /// (an org limit lowered below a budget never rewrites the budget).
    pub clipped: bool,

    /// `min(budget, organization limit)`: what actually bounds the harbor at
    /// this level. `-1` = unlimited.
    pub effective: i64,

    /// `total_gb`, `by_backend.<backend>` or `by_product.<Product>`.
    pub key: String,

    /// The organization's effective limit at the same level, when it has one
    /// (`-1` = unlimited). `total_gb` has none: it counts Kafka, which
    /// `max_storage_gb` does not, so the two are not compared.
    pub organization_limit: Option<i64>,

    pub over_limit: bool,

    pub product: Option<VolumeProduct>,

    pub scope: StorageLimitScope,

    pub status: QuotaStatus,

    /// GiB the harbor holds at this level.
    pub usage: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HarborBudgetCell {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        budget: i64,
        clipped: bool,
        effective: i64,
        key: impl Into<String>,
        over_limit: bool,
        scope: impl Into<StorageLimitScope>,
        status: impl Into<QuotaStatus>,
        usage: i64,
    ) -> Self {
        Self {
            backend: None,
            budget,
            clipped,
            effective,
            key: key.into(),
            organization_limit: None,
            over_limit,
            product: None,
            scope: scope.into(),
            status: status.into(),
            usage,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HarborBudgetCell {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("backend")?;
        let field_1 = fields.required("budget")?;
        let field_2 = fields.required("clipped")?;
        let field_3 = fields.required("effective")?;
        let field_4 = fields.required("key")?;
        let field_5 = fields.optional("organization_limit")?;
        let field_6 = fields.required("over_limit")?;
        let field_7 = fields.optional("product")?;
        let field_8 = fields.required("scope")?;
        let field_9 = fields.required("status")?;
        let field_10 = fields.required("usage")?;
        let rest = fields.rest()?;
        Ok(Self {
            backend: field_0,
            budget: field_1,
            clipped: field_2,
            effective: field_3,
            key: field_4,
            organization_limit: field_5,
            over_limit: field_6,
            product: field_7,
            scope: field_8,
            status: field_9,
            usage: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HarborBudgetCell {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "backend", &self.backend)?;
        out.put("budget", &self.budget)?;
        out.put("clipped", &self.clipped)?;
        out.put("effective", &self.effective)?;
        out.put("key", &self.key)?;
        crate::models::codec::put_some(out, "organization_limit", &self.organization_limit)?;
        out.put("over_limit", &self.over_limit)?;
        crate::models::codec::put_some(out, "product", &self.product)?;
        out.put("scope", &self.scope)?;
        out.put("status", &self.status)?;
        out.put("usage", &self.usage)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HarborBudgetCell {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HarborBudgetCell {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
