// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a detector saw. Counts, the window and query fingerprint hashes only:
/// never SQL text and never table names.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(VerdictEvidenceConverter))]
public abstract partial record VerdictEvidence
{
    private VerdictEvidence() { }

    /// <summary>The <c>rule</c> tag of this variant.</summary>
    public abstract string Rule { get; }

    /// <summary>The <c>looping_agent</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record LoopingAgent(VerdictEvidenceLoopingAgentVariant Value) : VerdictEvidence
    {
        /// <inheritdoc/>
        public override string Rule => "looping_agent";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="LoopingAgent"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator VerdictEvidence(VerdictEvidenceLoopingAgentVariant value) =>
        new LoopingAgent(value);

    /// <summary>The <c>catalogue_sweep</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record CatalogueSweep(VerdictEvidenceCatalogueSweepVariant Value) : VerdictEvidence
    {
        /// <inheritdoc/>
        public override string Rule => "catalogue_sweep";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="CatalogueSweep"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator VerdictEvidence(VerdictEvidenceCatalogueSweepVariant value) =>
        new CatalogueSweep(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>rule</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : VerdictEvidence
    {
        /// <inheritdoc/>
        public override string Rule => Tag;

        /// <inheritdoc/>
        public bool Equals(Unrecognized? other) =>
            other is not null
            && base.Equals(other)
            && Tag == other.Tag
            && global::Hyperfluid.Equality.Equal(Raw, other.Raw);

        /// <inheritdoc/>
        public override int GetHashCode() => HashCode.Combine(base.GetHashCode(), Tag);
    }
}

internal sealed class VerdictEvidenceConverter : JsonConverter<VerdictEvidence>
{
    public override VerdictEvidence Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "rule") switch
        {
            "looping_agent" => new VerdictEvidence.LoopingAgent(
                Json.Deserialize<VerdictEvidenceLoopingAgentVariant>(root, options)
            ),
            "catalogue_sweep" => new VerdictEvidence.CatalogueSweep(
                Json.Deserialize<VerdictEvidenceCatalogueSweepVariant>(root, options)
            ),
            var tag => new VerdictEvidence.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, VerdictEvidence value, JsonSerializerOptions options)
    {
        if (value is VerdictEvidence.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case VerdictEvidence.LoopingAgent variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case VerdictEvidence.CatalogueSweep variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "rule", value.Rule, fields, options);
    }
}
