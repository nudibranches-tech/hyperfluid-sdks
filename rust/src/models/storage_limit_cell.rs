// this file is @generated
use super::{
    quota_status::QuotaStatus, storage_limit_scope::StorageLimitScope,
    volume_product::VolumeProduct,
};

/// One cell of the organization's limits.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct StorageLimitCell {
    pub backend: Option<String>,

    /// What applies, `-1` = unlimited. Absent: no limit at this cell.
    pub effective: Option<i64>,

    /// The key names a backend this cluster does not have: the limit is
    /// inert (a plan is platform-wide, so this is legal, just worth a look).
    pub inert: bool,

    /// The key in `storage_limits`, e.g. `by_backend.ceph-block`.
    pub key: String,

    /// Usage is above the effective limit (a limit lowered below what is in
    /// use). Nothing is deleted; the cell just cannot grow.
    pub over_limit: bool,

    /// The organization's override, `-1` = unlimited. Absent: none, or the
    /// view carries no plan provenance.
    pub override_limit: Option<i64>,

    /// The plan's value, `-1` = unlimited. Absent: the plan sets none, or the
    /// view carries no plan provenance.
    pub plan: Option<i64>,

    pub product: Option<VolumeProduct>,

    pub scope: StorageLimitScope,

    pub status: QuotaStatus,

    /// `GiB` or `volumes`.
    pub unit: String,

    /// What is in use at this cell. Absent for `max_volume_gb` (a per-volume
    /// ceiling has no running total).
    pub usage: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StorageLimitCell {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        inert: bool,
        key: impl Into<String>,
        over_limit: bool,
        scope: impl Into<StorageLimitScope>,
        status: impl Into<QuotaStatus>,
        unit: impl Into<String>,
    ) -> Self {
        Self {
            backend: None,
            effective: None,
            inert,
            key: key.into(),
            over_limit,
            override_limit: None,
            plan: None,
            product: None,
            scope: scope.into(),
            status: status.into(),
            unit: unit.into(),
            usage: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StorageLimitCell {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("backend")?;
        let field_1 = fields.optional("effective")?;
        let field_2 = fields.required("inert")?;
        let field_3 = fields.required("key")?;
        let field_4 = fields.required("over_limit")?;
        let field_5 = fields.optional("override_limit")?;
        let field_6 = fields.optional("plan")?;
        let field_7 = fields.optional("product")?;
        let field_8 = fields.required("scope")?;
        let field_9 = fields.required("status")?;
        let field_10 = fields.required("unit")?;
        let field_11 = fields.optional("usage")?;
        let rest = fields.rest()?;
        Ok(Self {
            backend: field_0,
            effective: field_1,
            inert: field_2,
            key: field_3,
            over_limit: field_4,
            override_limit: field_5,
            plan: field_6,
            product: field_7,
            scope: field_8,
            status: field_9,
            unit: field_10,
            usage: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StorageLimitCell {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "backend", &self.backend)?;
        crate::models::codec::put_some(out, "effective", &self.effective)?;
        out.put("inert", &self.inert)?;
        out.put("key", &self.key)?;
        out.put("over_limit", &self.over_limit)?;
        crate::models::codec::put_some(out, "override_limit", &self.override_limit)?;
        crate::models::codec::put_some(out, "plan", &self.plan)?;
        crate::models::codec::put_some(out, "product", &self.product)?;
        out.put("scope", &self.scope)?;
        out.put("status", &self.status)?;
        out.put("unit", &self.unit)?;
        crate::models::codec::put_some(out, "usage", &self.usage)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StorageLimitCell {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StorageLimitCell {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
