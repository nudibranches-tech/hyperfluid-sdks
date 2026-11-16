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
/// A widget configuration. Unset optional fields stay unset on the agent: their
/// defaults are applied where they are used, never stored.
/// </summary>
public sealed partial record AiAgentWidgetConfig
{
    /// <summary>
    /// Accept any origin. Deliberately explicit; the console flags it.
    /// </summary>
    [JsonPropertyName("allow_any_origin")]
    public bool? AllowAnyOrigin { get; init; }

    /// <summary>
    /// Origins allowed to embed the widget, each <c>https://host[:port]</c>
    /// (<c>http://</c> only for localhost). Required unless <c>allow_any_origin</c>.
    /// </summary>
    [JsonPropertyName("allowed_origins")]
    public IReadOnlyList<string>? AllowedOrigins { get; init; }

    /// <summary>
    /// <c>#rrggbb</c>. Refused when neither dark nor white text reaches WCAG AA on it.
    /// </summary>
    [JsonPropertyName("colour")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Colour { get; init; }

    /// <summary>The <c>greeting</c> property.</summary>
    [JsonPropertyName("greeting")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Greeting { get; init; }

    /// <summary>
    /// <c>fr</c> or <c>en</c>.
    /// </summary>
    [JsonPropertyName("lang")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Lang { get; init; }

    /// <summary>
    /// Longest visitor question, 1-4000 characters. Unset: 800.
    /// </summary>
    [JsonPropertyName("max_question_length")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> MaxQuestionLength { get; init; }

    /// <summary>
    /// The customer's privacy notice, <c>https://</c>. Required.
    /// </summary>
    [JsonPropertyName("privacy_url")]
    public required string PrivacyUrl { get; init; }

    /// <summary>
    /// Idle widget conversations are kept this long, 1-720 hours. Unset: 24.
    /// </summary>
    [JsonPropertyName("session_retention_hours")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> SessionRetentionHours { get; init; }

    /// <summary>
    /// Up to 6 suggestion chips, 200 characters each.
    /// </summary>
    [JsonPropertyName("suggestions")]
    public IReadOnlyList<string>? Suggestions { get; init; }

    /// <summary>The <c>title</c> property.</summary>
    [JsonPropertyName("title")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Title { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentWidgetConfig? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AllowAnyOrigin, other.AllowAnyOrigin)
        && global::Hyperfluid.Equality.Equal(AllowedOrigins, other.AllowedOrigins)
        && global::Hyperfluid.Equality.Equal(Colour, other.Colour)
        && global::Hyperfluid.Equality.Equal(Greeting, other.Greeting)
        && global::Hyperfluid.Equality.Equal(Lang, other.Lang)
        && global::Hyperfluid.Equality.Equal(MaxQuestionLength, other.MaxQuestionLength)
        && global::Hyperfluid.Equality.Equal(PrivacyUrl, other.PrivacyUrl)
        && global::Hyperfluid.Equality.Equal(SessionRetentionHours, other.SessionRetentionHours)
        && global::Hyperfluid.Equality.Equal(Suggestions, other.Suggestions)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AllowAnyOrigin));
        hash.Add(global::Hyperfluid.Equality.Hash(AllowedOrigins));
        hash.Add(global::Hyperfluid.Equality.Hash(Colour));
        hash.Add(global::Hyperfluid.Equality.Hash(Greeting));
        hash.Add(global::Hyperfluid.Equality.Hash(Lang));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxQuestionLength));
        hash.Add(global::Hyperfluid.Equality.Hash(PrivacyUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionRetentionHours));
        hash.Add(global::Hyperfluid.Equality.Hash(Suggestions));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
