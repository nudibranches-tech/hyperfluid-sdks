// this file is @generated

/// The public read: overrides already shaped as i18next resource bundles,
/// keyed by console namespace (`signup`, `invite`, `system`) and nested exactly
/// like the shipped locale files, so the SPA merges them in without mapping
/// anything itself.
///
/// Only overridden keys appear. An empty `bundles` is the normal answer on a
/// deployment that never customised the copy.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PublicSignupPageCopy {
    /// `{ "signup": { "brand": { "tagline": "…" } } }`
    pub bundles: std::collections::HashMap<String, serde_json::Value>,

    pub locale: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PublicSignupPageCopy {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bundles: std::collections::HashMap<String, serde_json::Value>,
        locale: impl Into<String>,
    ) -> Self {
        Self {
            bundles,
            locale: locale.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PublicSignupPageCopy {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bundles")?;
        let field_1 = fields.required("locale")?;
        let rest = fields.rest()?;
        Ok(Self {
            bundles: field_0,
            locale: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PublicSignupPageCopy {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bundles", &self.bundles)?;
        out.put("locale", &self.locale)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PublicSignupPageCopy {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PublicSignupPageCopy {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
