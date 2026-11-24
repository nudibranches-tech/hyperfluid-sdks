// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamCoverageCounts {
    pub blocked: i32,

    pub candidate: i32,

    pub covered: i32,

    pub deferred: i32,

    pub in_progress: i32,

    pub not_applicable: i32,

    pub out_of_scope: i32,

    pub planned: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamCoverageCounts {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        blocked: i32,
        candidate: i32,
        covered: i32,
        deferred: i32,
        in_progress: i32,
        not_applicable: i32,
        out_of_scope: i32,
        planned: i32,
    ) -> Self {
        Self {
            blocked,
            candidate,
            covered,
            deferred,
            in_progress,
            not_applicable,
            out_of_scope,
            planned,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamCoverageCounts {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("blocked")?;
        let field_1 = fields.required("candidate")?;
        let field_2 = fields.required("covered")?;
        let field_3 = fields.required("deferred")?;
        let field_4 = fields.required("in_progress")?;
        let field_5 = fields.required("not_applicable")?;
        let field_6 = fields.required("out_of_scope")?;
        let field_7 = fields.required("planned")?;
        let rest = fields.rest()?;
        Ok(Self {
            blocked: field_0,
            candidate: field_1,
            covered: field_2,
            deferred: field_3,
            in_progress: field_4,
            not_applicable: field_5,
            out_of_scope: field_6,
            planned: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamCoverageCounts {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("blocked", &self.blocked)?;
        out.put("candidate", &self.candidate)?;
        out.put("covered", &self.covered)?;
        out.put("deferred", &self.deferred)?;
        out.put("in_progress", &self.in_progress)?;
        out.put("not_applicable", &self.not_applicable)?;
        out.put("out_of_scope", &self.out_of_scope)?;
        out.put("planned", &self.planned)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamCoverageCounts {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamCoverageCounts {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
