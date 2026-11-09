// this file is @generated
use super::catalog_failure_kind::CatalogFailureKind;

/// One catalog that did not answer, and the reason it did not.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CatalogIntrospectionFailure {
    pub catalog_name: String,

    /// Operator-facing explanation. Already enriched by the time it leaves the
    /// console for the kinds that have an actionable remedy — see [`kind`].
    ///
    /// [`kind`]: CatalogIntrospectionFailure::kind
    pub error: String,

    pub kind: CatalogFailureKind,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CatalogIntrospectionFailure {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        catalog_name: impl Into<String>,
        error: impl Into<String>,
        kind: impl Into<CatalogFailureKind>,
    ) -> Self {
        Self {
            catalog_name: catalog_name.into(),
            error: error.into(),
            kind: kind.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CatalogIntrospectionFailure {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("catalog_name")?;
        let field_1 = fields.required("error")?;
        let field_2 = fields.required("kind")?;
        let rest = fields.rest()?;
        Ok(Self {
            catalog_name: field_0,
            error: field_1,
            kind: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CatalogIntrospectionFailure {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("catalog_name", &self.catalog_name)?;
        out.put("error", &self.error)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CatalogIntrospectionFailure {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CatalogIntrospectionFailure {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
