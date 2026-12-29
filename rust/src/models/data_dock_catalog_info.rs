// this file is @generated
use super::{workload_egress::WorkloadEgress, workload_egress_status::WorkloadEgressStatus};

/// Status of one catalog, as returned by `GET /api/v1/data-docks/{data_dock_id}/catalogs`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DataDockCatalogInfo {
    pub egress: Option<WorkloadEgress>,

    pub egress_status: Option<WorkloadEgressStatus>,

    /// Connector kind as a lowercase string (e.g. `"iceberg"`, `"tpch"`).
    /// Derived from `spec.type` via `TrinoCatalogType`'s `Display` impl.
    pub kind: String,

    /// Human-readable operator message (`status.message`), or `null`.
    pub message: Option<String>,

    /// Catalog name.
    pub name: String,

    /// Current phase of the catalog, or `null` when the platform has not reported one yet.
    pub phase: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDockCatalogInfo {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
            egress: None,
            egress_status: None,
            kind: kind.into(),
            message: None,
            name: name.into(),
            phase: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DataDockCatalogInfo {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("egress")?;
        let field_1 = fields.optional("egress_status")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.optional("message")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.optional("phase")?;
        let rest = fields.rest()?;
        Ok(Self {
            egress: field_0,
            egress_status: field_1,
            kind: field_2,
            message: field_3,
            name: field_4,
            phase: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DataDockCatalogInfo {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "egress_status", &self.egress_status)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DataDockCatalogInfo {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DataDockCatalogInfo {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
