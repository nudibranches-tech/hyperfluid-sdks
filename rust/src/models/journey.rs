// this file is @generated
use super::journey_step::JourneyStep;

/// The ordered steps a Role takes through Needs and Screens (`j<n>`, shown J-n).
#[derive(Clone, Debug, PartialEq)]
pub struct Journey {
    pub id: String,

    /// The Role id that takes it.
    pub role: String,

    pub steps: Option<Vec<JourneyStep>>,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Journey {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: impl Into<String>, role: impl Into<String>, title: impl Into<String>) -> Self {
        Self {
            id: id.into(),
            role: role.into(),
            steps: None,
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `steps`.
    #[must_use]
    pub fn steps(mut self, steps: impl Into<Vec<JourneyStep>>) -> Self {
        self.steps = Some(steps.into());
        self
    }
}

impl crate::models::codec::Decode for Journey {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("role")?;
        let field_2 = fields.optional("steps")?;
        let field_3 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            role: field_1,
            steps: field_2,
            title: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Journey {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("role", &self.role)?;
        crate::models::codec::put_some(out, "steps", &self.steps)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Journey {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Journey {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
