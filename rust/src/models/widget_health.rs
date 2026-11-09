// this file is @generated

/// Per-widget result of a dashboard health check (issue #2961).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WidgetHealth {
    /// The Trino validation error when `ok` is false.
    pub error: Option<String>,

    pub ok: bool,

    pub title: String,

    pub widget_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WidgetHealth {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(ok: bool, title: impl Into<String>, widget_id: uuid::Uuid) -> Self {
        Self {
            error: None,
            ok,
            title: title.into(),
            widget_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WidgetHealth {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("error")?;
        let field_1 = fields.required("ok")?;
        let field_2 = fields.required("title")?;
        let field_3 = fields.required("widget_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            error: field_0,
            ok: field_1,
            title: field_2,
            widget_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WidgetHealth {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "error", &self.error)?;
        out.put("ok", &self.ok)?;
        out.put("title", &self.title)?;
        out.put("widget_id", &self.widget_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WidgetHealth {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WidgetHealth {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
