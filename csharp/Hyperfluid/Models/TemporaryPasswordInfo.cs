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
/// The caller's temporary password for one database. The password itself is
/// known to the client that generated it, and to nobody else.
/// </summary>
public sealed partial record TemporaryPasswordInfo
{
    /// <summary>
    /// Whether one can be asked for: <c>false</c> comes with a reason.
    /// </summary>
    [JsonPropertyName("available")]
    public required bool Available { get; init; }

    /// <summary>
    /// When it ends, or ended, by itself.
    /// </summary>
    [JsonPropertyName("expires_at")]
    public DateTimeOffset? ExpiresAt { get; init; }

    /// <summary>
    /// The longest one may last, in minutes (0: none).
    /// </summary>
    [JsonPropertyName("max_minutes")]
    public required int MaxMinutes { get; init; }

    /// <summary>
    /// The <c>password_id</c> it was asked for with: a client that made one can tell
    /// that another one took its place.
    /// </summary>
    [JsonPropertyName("password_id")]
    public Guid? PasswordId { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required TemporaryPasswordState State { get; init; }

    /// <summary>The <c>unavailable_reason</c> property.</summary>
    [JsonPropertyName("unavailable_reason")]
    public TemporaryPasswordUnavailableReason? UnavailableReason { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TemporaryPasswordInfo? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Available, other.Available)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(MaxMinutes, other.MaxMinutes)
        && global::Hyperfluid.Equality.Equal(PasswordId, other.PasswordId)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(UnavailableReason, other.UnavailableReason)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Available));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxMinutes));
        hash.Add(global::Hyperfluid.Equality.Hash(PasswordId));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(UnavailableReason));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
