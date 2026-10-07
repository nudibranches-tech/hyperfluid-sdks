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
/// Set one ceiling on one API key.
/// </summary>
/// <remarks>
/// Organization-wide ceilings are deliberately NOT settable here: they bound
/// the platform's exposure and are the cockpit's to set. An org admin
/// allocates inside what was sold.
/// </remarks>
public sealed partial record SetKeyBudgetBody
{
    /// <summary>The <c>api_key_id</c> property.</summary>
    [JsonPropertyName("api_key_id")]
    public required Guid ApiKeyId { get; init; }

    /// <summary>
    /// Whole credits, as a human types them.
    /// </summary>
    [JsonPropertyName("credits")]
    public required long Credits { get; init; }

    /// <summary>The <c>window</c> property.</summary>
    [JsonPropertyName("window")]
    public required SpendWindow Window { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SetKeyBudgetBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApiKeyId, other.ApiKeyId)
        && global::Hyperfluid.Equality.Equal(Credits, other.Credits)
        && global::Hyperfluid.Equality.Equal(Window, other.Window)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApiKeyId));
        hash.Add(global::Hyperfluid.Equality.Hash(Credits));
        hash.Add(global::Hyperfluid.Equality.Hash(Window));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
