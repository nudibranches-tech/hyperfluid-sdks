// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>UpdateSavedQueryRequest</c> object.</summary>
public sealed partial record UpdateSavedQueryRequest
{
    /// <summary>
    /// Omitted leaves the alert choice unchanged.
    /// </summary>
    [JsonPropertyName("alert_on_failure")]
    public bool? AlertOnFailure { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>
    /// Absent = keep the current schedule; <c>null</c> = unschedule the query;
    /// a string = replace the cron.
    /// </summary>
    /// <remarks>
    /// This is a double option on purpose. With a plain <c>Option&lt;String&gt;</c> serde
    /// folds "absent" and "explicit null" together, and the repository's
    /// <c>.or(current)</c> fallback then writes the old cron back — which left no
    /// request at all that could stop a scheduled query.
    /// </remarks>
    [JsonPropertyName("schedule")]
    public string? Schedule { get; init; }

    /// <summary>
    /// Absent = keep the current account; a value = reassign the schedule to
    /// it. Deliberately *not* a double option: there is no request that
    /// detaches an account while leaving the schedule active, because that
    /// would be a schedule nothing can authorize. Clearing the <c>schedule</c>
    /// clears this alongside it.
    /// </summary>
    [JsonPropertyName("service_account_id")]
    public Guid? ServiceAccountId { get; init; }

    /// <summary>The <c>sql_text</c> property.</summary>
    [JsonPropertyName("sql_text")]
    public string? SqlText { get; init; }

    /// <summary>
    /// Omitted leaves suspended state unchanged. <c>Some(false)</c> (an explicit
    /// resume) with no schedule text change also recomputes <c>next_run_at</c>
    /// fresh from now, rather than firing immediately on a stale, long-past
    /// value.
    /// </summary>
    [JsonPropertyName("suspended")]
    public bool? Suspended { get; init; }

    /// <summary>The <c>tags</c> property.</summary>
    [JsonPropertyName("tags")]
    public IReadOnlyList<string>? Tags { get; init; }

    /// <summary>The <c>title</c> property.</summary>
    [JsonPropertyName("title")]
    public string? Title { get; init; }

    /// <summary>The <c>visibility</c> property.</summary>
    [JsonPropertyName("visibility")]
    public string? Visibility { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateSavedQueryRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AlertOnFailure, other.AlertOnFailure)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Schedule, other.Schedule)
        && global::Hyperfluid.Equality.Equal(ServiceAccountId, other.ServiceAccountId)
        && global::Hyperfluid.Equality.Equal(SqlText, other.SqlText)
        && global::Hyperfluid.Equality.Equal(Suspended, other.Suspended)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(Visibility, other.Visibility)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AlertOnFailure));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Schedule));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountId));
        hash.Add(global::Hyperfluid.Equality.Hash(SqlText));
        hash.Add(global::Hyperfluid.Equality.Hash(Suspended));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(Visibility));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
