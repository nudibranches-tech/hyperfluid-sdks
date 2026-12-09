// this file is @generated
use super::{draft_spec::DraftSpec, plan_view::PlanView};

/// The end: the assembled Spec (a draft) or the stored Plan (a Plan), the lines dropped and
/// what is still wrong.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DraftEventDoneVariant {
    pub dropped: i32,

    pub issues: Vec<String>,

    pub plan: Option<PlanView>,

    pub spec: Option<DraftSpec>,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftEventDoneVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(dropped: i32, issues: Vec<String>) -> Self {
        Self {
            dropped,
            issues,
            plan: None,
            spec: None,
            r#type: "done".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DraftEventDoneVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("dropped")?;
        let field_1 = fields.required("issues")?;
        let field_2 = fields.optional("plan")?;
        let field_3 = fields.optional("spec")?;
        let field_4 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            dropped: field_0,
            issues: field_1,
            plan: field_2,
            spec: field_3,
            r#type: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftEventDoneVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("dropped", &self.dropped)?;
        out.put("issues", &self.issues)?;
        crate::models::codec::put_some(out, "plan", &self.plan)?;
        crate::models::codec::put_some(out, "spec", &self.spec)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftEventDoneVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftEventDoneVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
