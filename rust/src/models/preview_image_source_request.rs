// this file is @generated
use super::git_image_source::GitImageSource;

#[derive(Clone, Debug, PartialEq)]
pub struct PreviewImageSourceRequest {
    /// Name of the app being created: the container key when
    /// `source.container` is not set.
    pub app_name: Option<Option<String>>,

    pub source: GitImageSource,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PreviewImageSourceRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(source: GitImageSource) -> Self {
        Self {
            app_name: None,
            source,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `app_name`.
    #[must_use]
    pub fn app_name(mut self, app_name: impl Into<String>) -> Self {
        self.app_name = Some(Some(app_name.into()));
        self
    }

    /// Sends `app_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_app_name(mut self) -> Self {
        self.app_name = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PreviewImageSourceRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("app_name")?;
        let field_1 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            app_name: field_0,
            source: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PreviewImageSourceRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "app_name", &self.app_name)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PreviewImageSourceRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PreviewImageSourceRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
