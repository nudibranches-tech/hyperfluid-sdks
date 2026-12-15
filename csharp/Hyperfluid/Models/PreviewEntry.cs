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
/// A Preview as the Deployments tab and the Change header list it.
/// </summary>
public sealed partial record PreviewEntry
{
    /// <summary>
    /// The app's name: <c>&lt;slug&gt;-c&lt;n&gt;</c>.
    /// </summary>
    [JsonPropertyName("app_slug")]
    public required string AppSlug { get; init; }

    /// <summary>
    /// Every app it runs, one per part; empty for a Preview of before parts, whose one app is
    /// <c>container_app_id</c>.
    /// </summary>
    [JsonPropertyName("apps")]
    public IReadOnlyList<PlaceAppView>? Apps { get; init; }

    /// <summary>
    /// The Build the Preview runs.
    /// </summary>
    [JsonPropertyName("build_id")]
    public Guid? BuildId { get; init; }

    /// <summary>
    /// The caller may press Start now.
    /// </summary>
    [JsonPropertyName("can_start")]
    public required bool CanStart { get; init; }

    /// <summary>
    /// The caller may press Stop now.
    /// </summary>
    [JsonPropertyName("can_stop")]
    public required bool CanStop { get; init; }

    /// <summary>The <c>change_id</c> property.</summary>
    [JsonPropertyName("change_id")]
    public required Guid ChangeId { get; init; }

    /// <summary>The <c>change_status</c> property.</summary>
    [JsonPropertyName("change_status")]
    public required ChangeStatus ChangeStatus { get; init; }

    /// <summary>
    /// The container app that serves it (its page in Container apps).
    /// </summary>
    [JsonPropertyName("container_app_id")]
    public Guid? ContainerAppId { get; init; }

    /// <summary>The <c>number</c> property.</summary>
    [JsonPropertyName("number")]
    public required int Number { get; init; }

    /// <summary>
    /// Its own infrastructure (Postgres, buckets), from the ledger; empty for a Preview without
    /// any.
    /// </summary>
    [JsonPropertyName("resources")]
    public IReadOnlyList<PlaceResourceView>? Resources { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required PreviewPowerView State { get; init; }

    /// <summary>The <c>title</c> property.</summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>The <c>url</c> property.</summary>
    [JsonPropertyName("url")]
    public string? Url { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PreviewEntry? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AppSlug, other.AppSlug)
        && global::Hyperfluid.Equality.Equal(Apps, other.Apps)
        && global::Hyperfluid.Equality.Equal(BuildId, other.BuildId)
        && global::Hyperfluid.Equality.Equal(CanStart, other.CanStart)
        && global::Hyperfluid.Equality.Equal(CanStop, other.CanStop)
        && global::Hyperfluid.Equality.Equal(ChangeId, other.ChangeId)
        && global::Hyperfluid.Equality.Equal(ChangeStatus, other.ChangeStatus)
        && global::Hyperfluid.Equality.Equal(ContainerAppId, other.ContainerAppId)
        && global::Hyperfluid.Equality.Equal(Number, other.Number)
        && global::Hyperfluid.Equality.Equal(Resources, other.Resources)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AppSlug));
        hash.Add(global::Hyperfluid.Equality.Hash(Apps));
        hash.Add(global::Hyperfluid.Equality.Hash(BuildId));
        hash.Add(global::Hyperfluid.Equality.Hash(CanStart));
        hash.Add(global::Hyperfluid.Equality.Hash(CanStop));
        hash.Add(global::Hyperfluid.Equality.Hash(ChangeId));
        hash.Add(global::Hyperfluid.Equality.Hash(ChangeStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(ContainerAppId));
        hash.Add(global::Hyperfluid.Equality.Hash(Number));
        hash.Add(global::Hyperfluid.Equality.Hash(Resources));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
