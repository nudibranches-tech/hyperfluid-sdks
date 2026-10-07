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
/// The assistant's grounded answer plus machine-usable pointers the UI turns
/// into one-click chips: <c>suggested_object_types</c>/<c>suggested_actions</c> are
/// <c>api_name</c>s that MUST exist in the model (the server drops any the LLM
/// invents before returning — same defence-in-depth posture as
/// <c>sanitize_proposal</c>).
/// </summary>
public sealed partial record AssistantAnswer
{
    /// <summary>The <c>answer</c> property.</summary>
    [JsonPropertyName("answer")]
    public required string Answer { get; init; }

    /// <summary>The <c>suggested_actions</c> property.</summary>
    [JsonPropertyName("suggested_actions")]
    public IReadOnlyList<string>? SuggestedActions { get; init; }

    /// <summary>The <c>suggested_object_types</c> property.</summary>
    [JsonPropertyName("suggested_object_types")]
    public IReadOnlyList<string>? SuggestedObjectTypes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AssistantAnswer? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Answer, other.Answer)
        && global::Hyperfluid.Equality.Equal(SuggestedActions, other.SuggestedActions)
        && global::Hyperfluid.Equality.Equal(SuggestedObjectTypes, other.SuggestedObjectTypes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Answer));
        hash.Add(global::Hyperfluid.Equality.Hash(SuggestedActions));
        hash.Add(global::Hyperfluid.Equality.Hash(SuggestedObjectTypes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
