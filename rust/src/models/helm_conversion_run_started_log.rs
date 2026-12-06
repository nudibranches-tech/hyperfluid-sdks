// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HelmConversionRunStartedLog {
    pub clone_secret_id: uuid::Uuid,

    pub deliver: bool,

    /// `openCode` (`claudeCode` in entries written before it was retired).
    pub engine: String,

    pub harbor_id: uuid::Uuid,

    /// Absent for a run on a model of the organization's gateway, which holds no key.
    pub inference_key_secret_id: Option<uuid::Uuid>,

    pub repository_id: uuid::Uuid,

    pub run_id: uuid::Uuid,

    pub write_secret_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionRunStartedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        clone_secret_id: uuid::Uuid,
        deliver: bool,
        engine: impl Into<String>,
        harbor_id: uuid::Uuid,
        repository_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> Self {
        Self {
            clone_secret_id,
            deliver,
            engine: engine.into(),
            harbor_id,
            inference_key_secret_id: None,
            repository_id,
            run_id,
            write_secret_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionRunStartedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("clone_secret_id")?;
        let field_1 = fields.required("deliver")?;
        let field_2 = fields.required("engine")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.optional("inference_key_secret_id")?;
        let field_5 = fields.required("repository_id")?;
        let field_6 = fields.required("run_id")?;
        let field_7 = fields.optional("write_secret_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            clone_secret_id: field_0,
            deliver: field_1,
            engine: field_2,
            harbor_id: field_3,
            inference_key_secret_id: field_4,
            repository_id: field_5,
            run_id: field_6,
            write_secret_id: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionRunStartedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("clone_secret_id", &self.clone_secret_id)?;
        out.put("deliver", &self.deliver)?;
        out.put("engine", &self.engine)?;
        out.put("harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(
            out,
            "inference_key_secret_id",
            &self.inference_key_secret_id,
        )?;
        out.put("repository_id", &self.repository_id)?;
        out.put("run_id", &self.run_id)?;
        crate::models::codec::put_some(out, "write_secret_id", &self.write_secret_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionRunStartedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionRunStartedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
