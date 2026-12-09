// this file is @generated
use super::{
    design_component::DesignComponent, design_state::DesignState, journey_step_ref::JourneyStepRef,
};

/// A Screen of the Spec with everything the Design tab says of it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DesignScreen {
    pub components: Vec<DesignComponent>,

    /// Renders that failed.
    pub failed: i32,

    /// The feature it belongs to (the folder of `specs/`).
    pub feature: Option<String>,

    /// Findings over every state and width.
    pub findings: i32,

    pub id: String,

    pub journeys: Vec<JourneyStepRef>,

    /// The item key (`<product>/screen/s1`).
    pub key: String,

    pub look: Option<String>,

    pub path: Option<String>,

    pub purpose: String,

    /// Role ids.
    pub roles: Vec<String>,

    /// Need, Example, Access and Rule ids.
    pub serves: Vec<String>,

    pub states: Vec<DesignState>,

    pub title: String,

    pub widths: Vec<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DesignScreen {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        components: Vec<DesignComponent>,
        failed: i32,
        findings: i32,
        id: impl Into<String>,
        journeys: Vec<JourneyStepRef>,
        key: impl Into<String>,
        purpose: impl Into<String>,
        roles: Vec<String>,
        serves: Vec<String>,
        states: Vec<DesignState>,
        title: impl Into<String>,
        widths: Vec<i32>,
    ) -> Self {
        Self {
            components,
            failed,
            feature: None,
            findings,
            id: id.into(),
            journeys,
            key: key.into(),
            look: None,
            path: None,
            purpose: purpose.into(),
            roles,
            serves,
            states,
            title: title.into(),
            widths,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DesignScreen {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("components")?;
        let field_1 = fields.required("failed")?;
        let field_2 = fields.optional("feature")?;
        let field_3 = fields.required("findings")?;
        let field_4 = fields.required("id")?;
        let field_5 = fields.required("journeys")?;
        let field_6 = fields.required("key")?;
        let field_7 = fields.optional("look")?;
        let field_8 = fields.optional("path")?;
        let field_9 = fields.required("purpose")?;
        let field_10 = fields.required("roles")?;
        let field_11 = fields.required("serves")?;
        let field_12 = fields.required("states")?;
        let field_13 = fields.required("title")?;
        let field_14 = fields.required("widths")?;
        let rest = fields.rest()?;
        Ok(Self {
            components: field_0,
            failed: field_1,
            feature: field_2,
            findings: field_3,
            id: field_4,
            journeys: field_5,
            key: field_6,
            look: field_7,
            path: field_8,
            purpose: field_9,
            roles: field_10,
            serves: field_11,
            states: field_12,
            title: field_13,
            widths: field_14,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DesignScreen {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("components", &self.components)?;
        out.put("failed", &self.failed)?;
        crate::models::codec::put_some(out, "feature", &self.feature)?;
        out.put("findings", &self.findings)?;
        out.put("id", &self.id)?;
        out.put("journeys", &self.journeys)?;
        out.put("key", &self.key)?;
        crate::models::codec::put_some(out, "look", &self.look)?;
        crate::models::codec::put_some(out, "path", &self.path)?;
        out.put("purpose", &self.purpose)?;
        out.put("roles", &self.roles)?;
        out.put("serves", &self.serves)?;
        out.put("states", &self.states)?;
        out.put("title", &self.title)?;
        out.put("widths", &self.widths)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DesignScreen {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DesignScreen {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
