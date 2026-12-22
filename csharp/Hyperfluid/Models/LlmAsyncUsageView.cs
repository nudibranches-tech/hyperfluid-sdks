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
/// What an organization holds in the plane, against its limits.
/// </summary>
public sealed partial record LlmAsyncUsageView
{
    /// <summary>
    /// Jobs in a non-terminal state.
    /// </summary>
    [JsonPropertyName("active_jobs")]
    public required long ActiveJobs { get; init; }

    /// <summary>The <c>limits</c> property.</summary>
    [JsonPropertyName("limits")]
    public required LlmAsyncLimits Limits { get; init; }

    /// <summary>
    /// Items <c>pending</c> or <c>running</c>.
    /// </summary>
    [JsonPropertyName("queued_items")]
    public required long QueuedItems { get; init; }

    /// <summary>The <c>queued_items_limit</c> property.</summary>
    [JsonPropertyName("queued_items_limit")]
    public required long QueuedItemsLimit { get; init; }

    /// <summary>
    /// The retention rule's built-in value in hours (the organization's own rule applies to
    /// jobs finishing after it changed).
    /// </summary>
    [JsonPropertyName("retention_hours_default")]
    public required int RetentionHoursDefault { get; init; }

    /// <summary>
    /// Ciphertext and reserved bytes of its files and jobs not yet purged.
    /// </summary>
    [JsonPropertyName("stored_bytes")]
    public required long StoredBytes { get; init; }

    /// <summary>The <c>stored_bytes_limit</c> property.</summary>
    [JsonPropertyName("stored_bytes_limit")]
    public required long StoredBytesLimit { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LlmAsyncUsageView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ActiveJobs, other.ActiveJobs)
        && global::Hyperfluid.Equality.Equal(Limits, other.Limits)
        && global::Hyperfluid.Equality.Equal(QueuedItems, other.QueuedItems)
        && global::Hyperfluid.Equality.Equal(QueuedItemsLimit, other.QueuedItemsLimit)
        && global::Hyperfluid.Equality.Equal(RetentionHoursDefault, other.RetentionHoursDefault)
        && global::Hyperfluid.Equality.Equal(StoredBytes, other.StoredBytes)
        && global::Hyperfluid.Equality.Equal(StoredBytesLimit, other.StoredBytesLimit)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ActiveJobs));
        hash.Add(global::Hyperfluid.Equality.Hash(Limits));
        hash.Add(global::Hyperfluid.Equality.Hash(QueuedItems));
        hash.Add(global::Hyperfluid.Equality.Hash(QueuedItemsLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(RetentionHoursDefault));
        hash.Add(global::Hyperfluid.Equality.Hash(StoredBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(StoredBytesLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
