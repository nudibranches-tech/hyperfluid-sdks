// this file is @generated

/// CRD status summary for a single `TrinoCatalog`, as returned by
/// `GET /api/v1/data-docks/{data_dock_id}/catalogs`.
///
/// Carries the connector `kind` and the current operator reconcile `phase`
/// that the Trino metadata endpoint (`/catalog`) does not expose, letting the
/// SQL Engine Catalogs UI show type + status badges.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DataDockCatalogInfo {
    /// Connector kind as a lowercase string (e.g. `"iceberg"`, `"tpch"`).
    /// Derived from `spec.type` via [`TrinoCatalogType`]'s `Display` impl.
    pub kind: String,

    /// Human-readable operator message (`status.message`), or `null`.
    pub message: Option<String>,

    /// Catalog name (`spec.name` on the `TrinoCatalog` CR).
    pub name: String,

    /// Current reconcile phase (`status.phase`), or `null` if the operator
    /// has not yet written a status (CR just applied, no reconcile yet).
    pub phase: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDockCatalogInfo {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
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
        let field_0 = fields.required("kind")?;
        let field_1 = fields.optional("message")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.optional("phase")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            message: field_1,
            name: field_2,
            phase: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DataDockCatalogInfo {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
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
