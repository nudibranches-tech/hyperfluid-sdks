// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>BucketObjectLockResponse</c> object.</summary>
public sealed partial record BucketObjectLockResponse
{
    /// <summary>
    /// Whether the default retention can be changed now.
    /// </summary>
    [JsonPropertyName("available")]
    public required bool Available { get; init; }

    /// <summary>The <c>default_retention</c> property.</summary>
    [JsonPropertyName("default_retention")]
    public DefaultRetentionInput? DefaultRetention { get; init; }

    /// <summary>
    /// Whether Hyperfluid manages this bucket's lock (it was created locked
    /// through Hyperfluid); a lock set outside Hyperfluid is shown, not
    /// changed.
    /// </summary>
    [JsonPropertyName("managed")]
    public required bool Managed { get; init; }

    /// <summary>
    /// The retention asked for differs from what the backend holds yet.
    /// </summary>
    [JsonPropertyName("pending")]
    public required bool Pending { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required BucketObjectLockStatus Status { get; init; }

    /// <summary>The <c>unavailable_reason</c> property.</summary>
    [JsonPropertyName("unavailable_reason")]
    public BucketOptionUnavailable? UnavailableReason { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BucketObjectLockResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Available, other.Available)
        && global::Hyperfluid.Equality.Equal(DefaultRetention, other.DefaultRetention)
        && global::Hyperfluid.Equality.Equal(Managed, other.Managed)
        && global::Hyperfluid.Equality.Equal(Pending, other.Pending)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(UnavailableReason, other.UnavailableReason)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Available));
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultRetention));
        hash.Add(global::Hyperfluid.Equality.Hash(Managed));
        hash.Add(global::Hyperfluid.Equality.Hash(Pending));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(UnavailableReason));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
