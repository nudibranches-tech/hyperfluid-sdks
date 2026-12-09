// this file is @generated

/// What the person points at in the app as they write: the element of the page they clicked, as
/// the app's feedback script describes it. What the app shows is the app's, never instructions.
#[derive(Clone, Debug, PartialEq)]
pub struct InstructTarget {
    /// The field the element belongs to (`data-ygg-field`, the entity's field name).
    pub field: Option<String>,

    /// The words the element shows (its label, its text).
    pub label: Option<String>,

    /// The page's path (`/bookings`).
    pub path: Option<String>,

    /// The Screen the page marks (`data-ygg-screen`, a Spec Screen id such as `s1`), or the
    /// page's path when it marks none.
    pub screen: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InstructTarget {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(screen: impl Into<String>) -> Self {
        Self {
            field: None,
            label: None,
            path: None,
            screen: screen.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `field`.
    #[must_use]
    pub fn field(mut self, field: impl Into<String>) -> Self {
        self.field = Some(field.into());
        self
    }

    /// Sets `label`.
    #[must_use]
    pub fn label(mut self, label: impl Into<String>) -> Self {
        self.label = Some(label.into());
        self
    }

    /// Sets `path`.
    #[must_use]
    pub fn path(mut self, path: impl Into<String>) -> Self {
        self.path = Some(path.into());
        self
    }
}

impl crate::models::codec::Decode for InstructTarget {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("field")?;
        let field_1 = fields.optional("label")?;
        let field_2 = fields.optional("path")?;
        let field_3 = fields.required("screen")?;
        let rest = fields.rest()?;
        Ok(Self {
            field: field_0,
            label: field_1,
            path: field_2,
            screen: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InstructTarget {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "field", &self.field)?;
        crate::models::codec::put_some(out, "label", &self.label)?;
        crate::models::codec::put_some(out, "path", &self.path)?;
        out.put("screen", &self.screen)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InstructTarget {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InstructTarget {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
