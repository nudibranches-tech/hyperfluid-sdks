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
/// <c>PUT /findings/{identity_id}/owner-validation</c>: a member followed a
/// <c>needs_validation</c> lead's validation plan (<c>true</c>), or withdraws that
/// (<c>false</c>). The verdict and the triage state do not move.
/// </summary>
public sealed partial record RedTeamOwnerValidationRequest
{
    /// <summary>The <c>reason</c> property.</summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>The <c>validated</c> property.</summary>
    [JsonPropertyName("validated")]
    public required bool Validated { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamOwnerValidationRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(Validated, other.Validated)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(Validated));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
