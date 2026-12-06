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
/// One write approving would make.
/// </summary>
public sealed partial record PlannedWrite
{
    /// <summary>
    /// The end of what the slot holds today.
    /// </summary>
    [JsonPropertyName("current_ends_at")]
    public DateTimeOffset? CurrentEndsAt { get; init; }

    /// <summary>The <c>effect</c> property.</summary>
    [JsonPropertyName("effect")]
    public required PlannedEffect Effect { get; init; }

    /// <summary>
    /// When the access would end if approved now; <c>None</c> has no end.
    /// </summary>
    [JsonPropertyName("ends_at")]
    public DateTimeOffset? EndsAt { get; init; }

    /// <summary>The <c>principal</c> property.</summary>
    [JsonPropertyName("principal")]
    public required PrincipalRef Principal { get; init; }

    /// <summary>
    /// <c>None</c> is organization-wide.
    /// </summary>
    [JsonPropertyName("scope_path")]
    public string? ScopePath { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PlannedWrite? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CurrentEndsAt, other.CurrentEndsAt)
        && global::Hyperfluid.Equality.Equal(Effect, other.Effect)
        && global::Hyperfluid.Equality.Equal(EndsAt, other.EndsAt)
        && global::Hyperfluid.Equality.Equal(Principal, other.Principal)
        && global::Hyperfluid.Equality.Equal(ScopePath, other.ScopePath)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CurrentEndsAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Effect));
        hash.Add(global::Hyperfluid.Equality.Hash(EndsAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Principal));
        hash.Add(global::Hyperfluid.Equality.Hash(ScopePath));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
