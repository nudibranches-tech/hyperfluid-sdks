// this file is @generated
use super::file_mount_source_input::FileMountSourceInput;

#[derive(Clone, Debug, PartialEq)]
pub struct FileMountInput {
    /// Octal file mode as a string (e.g. `"0644"`, `"0400"`). Optional — the
    /// platform defaults to `0644` for inline files and `0400` for secret-backed
    /// files.
    pub mode: Option<Option<String>>,

    /// Absolute filesystem path inside the container, e.g.
    /// `/etc/nginx/conf.d/site.conf`. Must start with `/`.
    pub mount_path: String,

    pub source: FileMountSourceInput,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileMountInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(mount_path: impl Into<String>, source: impl Into<FileMountSourceInput>) -> Self {
        Self {
            mode: None,
            mount_path: mount_path.into(),
            source: source.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `mode`.
    #[must_use]
    pub fn mode(mut self, mode: impl Into<String>) -> Self {
        self.mode = Some(Some(mode.into()));
        self
    }

    /// Sends `mode` as `null`, clearing it.
    #[must_use]
    pub fn clear_mode(mut self) -> Self {
        self.mode = Some(None);
        self
    }
}

impl crate::models::codec::Decode for FileMountInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("mode")?;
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

impl crate::models::codec::Encode for FileMountInput {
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

impl serde::Serialize for FileMountInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FileMountInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
