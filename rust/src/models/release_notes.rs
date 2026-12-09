// this file is @generated
use super::{line::Line, requirements_tally::RequirementsTally};

/// The notes of a release (ADR-0060 D13.5), drafted from the Spec deltas of the Changes it
/// carries, never from commit messages; editable, outside `content_hash`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ReleaseNotes {
    /// Items modified.
    pub changed: Vec<Line>,

    /// What the release does to the data, from the migration ledger, in words (editable).
    pub database: String,

    /// What `describe` Changes wrote into the Spec of what was already built: never New, since
    /// users already had it (UX revision 9.8). Absent in notes kept before it existed.
    pub described: Option<Vec<Line>>,

    /// The Examples `fix` Changes made pass.
    pub fixed: Vec<Line>,

    /// What each Change's author wants users to know.
    pub for_users: Vec<Line>,

    /// The migrations the release runs, by file name: empty for none. Absent in notes recorded
    /// before it was kept, which read "not recorded", never "no migration".
    pub migrations: Option<Vec<String>>,

    /// Needs and Screens added by `feature` Changes.
    pub new: Vec<Line>,

    pub requirements: RequirementsTally,

    /// `revert` Changes.
    pub withdrawn: Vec<Line>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ReleaseNotes {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        changed: Vec<Line>,
        database: impl Into<String>,
        fixed: Vec<Line>,
        for_users: Vec<Line>,
        new: Vec<Line>,
        requirements: RequirementsTally,
        withdrawn: Vec<Line>,
    ) -> Self {
        Self {
            changed,
            database: database.into(),
            described: None,
            fixed,
            for_users,
            migrations: None,
            new,
            requirements,
            withdrawn,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ReleaseNotes {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("changed")?;
        let field_1 = fields.required("database")?;
        let field_2 = fields.optional("described")?;
        let field_3 = fields.required("fixed")?;
        let field_4 = fields.required("for_users")?;
        let field_5 = fields.optional("migrations")?;
        let field_6 = fields.required("new")?;
        let field_7 = fields.required("requirements")?;
        let field_8 = fields.required("withdrawn")?;
        let rest = fields.rest()?;
        Ok(Self {
            changed: field_0,
            database: field_1,
            described: field_2,
            fixed: field_3,
            for_users: field_4,
            migrations: field_5,
            new: field_6,
            requirements: field_7,
            withdrawn: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ReleaseNotes {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("changed", &self.changed)?;
        out.put("database", &self.database)?;
        crate::models::codec::put_some(out, "described", &self.described)?;
        out.put("fixed", &self.fixed)?;
        out.put("for_users", &self.for_users)?;
        crate::models::codec::put_some(out, "migrations", &self.migrations)?;
        out.put("new", &self.new)?;
        out.put("requirements", &self.requirements)?;
        out.put("withdrawn", &self.withdrawn)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ReleaseNotes {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ReleaseNotes {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
