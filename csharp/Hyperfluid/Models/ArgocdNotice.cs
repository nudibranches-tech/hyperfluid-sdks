// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(ArgocdNoticeConverter))]
public abstract partial record ArgocdNotice
{
    private ArgocdNotice() { }

    /// <summary>The <c>kind</c> tag of this variant.</summary>
    public abstract string Kind { get; }

    /// <summary>The <c>auto_sync_reenabled_outside</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AutoSyncReenabledOutside(ArgocdNoticeAutoSyncReenabledOutsideVariant Value) : ArgocdNotice
    {
        /// <inheritdoc/>
        public override string Kind => "auto_sync_reenabled_outside";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AutoSyncReenabledOutside"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ArgocdNotice(ArgocdNoticeAutoSyncReenabledOutsideVariant value) =>
        new AutoSyncReenabledOutside(value);

    /// <summary>The <c>revision_reverted</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record RevisionReverted(ArgocdNoticeRevisionRevertedVariant Value) : ArgocdNotice
    {
        /// <inheritdoc/>
        public override string Kind => "revision_reverted";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="RevisionReverted"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ArgocdNotice(ArgocdNoticeRevisionRevertedVariant value) =>
        new RevisionReverted(value);

    /// <summary>The <c>paused_outside_hyperfluid</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record PausedOutsideHyperfluid(ArgocdNoticePausedOutsideHyperfluidVariant Value) : ArgocdNotice
    {
        /// <inheritdoc/>
        public override string Kind => "paused_outside_hyperfluid";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="PausedOutsideHyperfluid"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ArgocdNotice(ArgocdNoticePausedOutsideHyperfluidVariant value) =>
        new PausedOutsideHyperfluid(value);

    /// <summary>The <c>sync_deferred</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record SyncDeferred(ArgocdNoticeSyncDeferredVariant Value) : ArgocdNotice
    {
        /// <inheritdoc/>
        public override string Kind => "sync_deferred";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="SyncDeferred"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ArgocdNotice(ArgocdNoticeSyncDeferredVariant value) => new SyncDeferred(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>kind</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : ArgocdNotice
    {
        /// <inheritdoc/>
        public override string Kind => Tag;

        /// <inheritdoc/>
        public bool Equals(Unrecognized? other) =>
            other is not null
            && base.Equals(other)
            && Tag == other.Tag
            && global::Hyperfluid.Equality.Equal(Raw, other.Raw);

        /// <inheritdoc/>
        public override int GetHashCode() => HashCode.Combine(base.GetHashCode(), Tag);
    }
}

internal sealed class ArgocdNoticeConverter : JsonConverter<ArgocdNotice>
{
    public override ArgocdNotice Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "kind") switch
        {
            "auto_sync_reenabled_outside" => new ArgocdNotice.AutoSyncReenabledOutside(
                Json.Deserialize<ArgocdNoticeAutoSyncReenabledOutsideVariant>(root, options)
            ),
            "revision_reverted" => new ArgocdNotice.RevisionReverted(
                Json.Deserialize<ArgocdNoticeRevisionRevertedVariant>(root, options)
            ),
            "paused_outside_hyperfluid" => new ArgocdNotice.PausedOutsideHyperfluid(
                Json.Deserialize<ArgocdNoticePausedOutsideHyperfluidVariant>(root, options)
            ),
            "sync_deferred" => new ArgocdNotice.SyncDeferred(
                Json.Deserialize<ArgocdNoticeSyncDeferredVariant>(root, options)
            ),
            var tag => new ArgocdNotice.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, ArgocdNotice value, JsonSerializerOptions options)
    {
        if (value is ArgocdNotice.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case ArgocdNotice.AutoSyncReenabledOutside variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case ArgocdNotice.RevisionReverted variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case ArgocdNotice.PausedOutsideHyperfluid variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case ArgocdNotice.SyncDeferred variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "kind", value.Kind, fields, options);
    }
}
