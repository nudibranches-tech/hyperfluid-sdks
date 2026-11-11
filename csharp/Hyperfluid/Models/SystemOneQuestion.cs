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
/// <c>instructions</c> and every description accept a string, an object or an
/// array; a non-string is read as its JSON text.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(SystemOneQuestionConverter))]
public abstract partial record SystemOneQuestion
{
    private SystemOneQuestion() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>choice</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Choice(SystemOneQuestionChoiceVariant Value) : SystemOneQuestion
    {
        /// <inheritdoc/>
        public override string Type => "choice";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Choice"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator SystemOneQuestion(SystemOneQuestionChoiceVariant value) => new Choice(value);

    /// <summary>The <c>noul</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Noul(SystemOneQuestionNoulVariant Value) : SystemOneQuestion
    {
        /// <inheritdoc/>
        public override string Type => "noul";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Noul"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator SystemOneQuestion(SystemOneQuestionNoulVariant value) => new Noul(value);

    /// <summary>The <c>score</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Score(SystemOneQuestionScoreVariant Value) : SystemOneQuestion
    {
        /// <inheritdoc/>
        public override string Type => "score";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Score"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator SystemOneQuestion(SystemOneQuestionScoreVariant value) => new Score(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : SystemOneQuestion
    {
        /// <inheritdoc/>
        public override string Type => Tag;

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

internal sealed class SystemOneQuestionConverter : JsonConverter<SystemOneQuestion>
{
    public override SystemOneQuestion Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "choice" => new SystemOneQuestion.Choice(Json.Deserialize<SystemOneQuestionChoiceVariant>(root, options)),
            "noul" => new SystemOneQuestion.Noul(Json.Deserialize<SystemOneQuestionNoulVariant>(root, options)),
            "score" => new SystemOneQuestion.Score(Json.Deserialize<SystemOneQuestionScoreVariant>(root, options)),
            var tag => new SystemOneQuestion.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, SystemOneQuestion value, JsonSerializerOptions options)
    {
        if (value is SystemOneQuestion.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case SystemOneQuestion.Choice variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case SystemOneQuestion.Noul variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case SystemOneQuestion.Score variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
