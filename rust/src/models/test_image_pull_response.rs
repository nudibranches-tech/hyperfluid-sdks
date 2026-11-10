// this file is @generated
use super::test_image_pull_failure::TestImagePullFailure;

/// Result of an interactive image-pull credential test.
///
/// The endpoint always returns `200 OK` on a completed test — `ok` discriminates
/// between a successful manifest probe and a structured registry-side failure.
/// Surfacing failures as part of a single response shape (rather than a 4xx with
/// a different body) keeps the generated OpenAPI client typed and lets the UI
/// branch on `reason` without piggy-backing on HTTP status codes.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TestImagePullResponse {
    pub failure: Option<TestImagePullFailure>,

    /// `true` when the registry returned a manifest, `false` for any
    /// structured pull failure (auth, not found, tag not found, network, …).
    pub ok: bool,

    /// Manifest digest reported by the registry, e.g. `sha256:…`. Present when
    /// `ok` is `true`.
    pub resolved_digest: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestImagePullResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(ok: bool) -> Self {
        Self {
            failure: None,
            ok,
            resolved_digest: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TestImagePullResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("failure")?;
        let field_1 = fields.required("ok")?;
        let field_2 = fields.optional("resolved_digest")?;
        let rest = fields.rest()?;
        Ok(Self {
            failure: field_0,
            ok: field_1,
            resolved_digest: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TestImagePullResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "failure", &self.failure)?;
        out.put("ok", &self.ok)?;
        crate::models::codec::put_some(out, "resolved_digest", &self.resolved_digest)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TestImagePullResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TestImagePullResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
