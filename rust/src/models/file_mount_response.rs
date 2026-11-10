// this file is @generated
use super::file_mount_source_response::FileMountSourceResponse;

/// A single file-mount entry returned as part of the CRD GET response.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FileMountResponse {
    /// Octal file mode, e.g. `"0644"`. `None` means the platform default will
    /// be used (`0644` for inline, `0400` for secret-backed).
    pub mode: Option<String>,

    /// Absolute filesystem path inside the container.
    pub mount_path: String,

    pub source: FileMountSourceResponse,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileMountResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(mount_path: impl Into<String>, source: impl Into<FileMountSourceResponse>) -> Self {
        Self {
            mode: None,
            mount_path: mount_path.into(),
            source: source.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FileMountResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("mode")?;
        let field_1 = fields.required("mount_path")?;
        let field_2 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            mode: field_0,
            mount_path: field_1,
            source: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FileMountResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "mode", &self.mode)?;
        out.put("mount_path", &self.mount_path)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FileMountResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FileMountResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
