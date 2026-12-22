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
/// The retention of deferred content for one organization: what applies, where it comes from,
/// and the bounds a new value must stay within.
/// </summary>
public sealed partial record LlmAsyncRetentionView
{
    /// <summary>
    /// Whether the plane runs on this platform: off, the rule cannot be set.
    /// </summary>
    [JsonPropertyName("available")]
    public required bool Available { get; init; }

    /// <summary>
    /// What applies without the organization's value: the platform default, else the built-in
    /// value.
    /// </summary>
    [JsonPropertyName("default_hours")]
    public required int DefaultHours { get; init; }

    /// <summary>
    /// Hours the content of a batch or an async request is kept after it ends, for jobs that end
    /// from now on.
    /// </summary>
    [JsonPropertyName("hours")]
    public required int Hours { get; init; }

    /// <summary>The <c>max_hours</c> property.</summary>
    [JsonPropertyName("max_hours")]
    public required int MaxHours { get; init; }

    /// <summary>The <c>min_hours</c> property.</summary>
    [JsonPropertyName("min_hours")]
    public required int MinHours { get; init; }

    /// <summary>
    /// The organization's own value, when it set one.
    /// </summary>
    [JsonPropertyName("organization_hours")]
    public int? OrganizationHours { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public required LlmAsyncRetentionSource Source { get; init; }

    /// <summary>
    /// When the organization's value was last set.
    /// </summary>
    [JsonPropertyName("updated_at")]
    public DateTimeOffset? UpdatedAt { get; init; }

    /// <summary>
    /// Who set the organization's value (an email, or a service account's client id).
    /// </summary>
    [JsonPropertyName("updated_by")]
    public string? UpdatedBy { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LlmAsyncRetentionView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Available, other.Available)
        && global::Hyperfluid.Equality.Equal(DefaultHours, other.DefaultHours)
        && global::Hyperfluid.Equality.Equal(Hours, other.Hours)
        && global::Hyperfluid.Equality.Equal(MaxHours, other.MaxHours)
        && global::Hyperfluid.Equality.Equal(MinHours, other.MinHours)
        && global::Hyperfluid.Equality.Equal(OrganizationHours, other.OrganizationHours)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(UpdatedBy, other.UpdatedBy)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Available));
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultHours));
        hash.Add(global::Hyperfluid.Equality.Hash(Hours));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxHours));
        hash.Add(global::Hyperfluid.Equality.Hash(MinHours));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationHours));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
