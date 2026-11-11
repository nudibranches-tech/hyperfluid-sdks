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
/// TypeSafe's <c>SystemOneRequest</c>: named questions about one state.
/// </summary>
public sealed partial record SystemOneRequest
{
    /// <summary>
    /// Not supported: a request carrying assets is refused.
    /// </summary>
    [JsonPropertyName("assets")]
    public JsonNode? Assets { get; init; }

    /// <summary>
    /// Required on the org-scoped surface; ignored on per-model routes.
    /// </summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>
    /// Question name → question, asked and answered in this order.
    /// </summary>
    [JsonPropertyName("questions")]
    public required IReadOnlyDictionary<string, SystemOneQuestion> Questions { get; init; }

    /// <summary>
    /// A string, or an object or array sent to the model as its JSON text.
    /// </summary>
    [JsonPropertyName("state")]
    public required JsonNode State { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SystemOneRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Assets, other.Assets)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(Questions, other.Questions)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Assets));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(Questions));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
