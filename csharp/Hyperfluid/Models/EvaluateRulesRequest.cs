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
/// The version to evaluate: a draft of the creation flow (a version card), or a Change.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(EvaluateRulesRequestConverter))]
public abstract partial record EvaluateRulesRequest
{
    private EvaluateRulesRequest() { }

    /// <summary>The <c>from</c> tag of this variant.</summary>
    public abstract string From { get; }

    /// <summary>The <c>draft</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Draft(EvaluateRulesRequestDraftVariant Value) : EvaluateRulesRequest
    {
        /// <inheritdoc/>
        public override string From => "draft";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Draft"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator EvaluateRulesRequest(EvaluateRulesRequestDraftVariant value) => new Draft(value);

    /// <summary>The <c>change</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Change(EvaluateRulesRequestChangeVariant Value) : EvaluateRulesRequest
    {
        /// <inheritdoc/>
        public override string From => "change";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Change"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator EvaluateRulesRequest(EvaluateRulesRequestChangeVariant value) => new Change(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>from</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : EvaluateRulesRequest
    {
        /// <inheritdoc/>
        public override string From => Tag;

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

internal sealed class EvaluateRulesRequestConverter : JsonConverter<EvaluateRulesRequest>
{
    public override EvaluateRulesRequest Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "from") switch
        {
            "draft" => new EvaluateRulesRequest.Draft(
                Json.Deserialize<EvaluateRulesRequestDraftVariant>(root, options)
            ),
            "change" => new EvaluateRulesRequest.Change(
                Json.Deserialize<EvaluateRulesRequestChangeVariant>(root, options)
            ),
            var tag => new EvaluateRulesRequest.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, EvaluateRulesRequest value, JsonSerializerOptions options)
    {
        if (value is EvaluateRulesRequest.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case EvaluateRulesRequest.Draft variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case EvaluateRulesRequest.Change variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "from", value.From, fields, options);
    }
}
