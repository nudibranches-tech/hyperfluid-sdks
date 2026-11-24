// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why an option cannot be set on a bucket of a zone: one enum for every
/// option, shared by the zone listing, the create refusals and the bucket
/// doors (the versioning door's answer included).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BucketOptionUnavailable>))]
public readonly partial record struct BucketOptionUnavailable(string Value) : IStringEnum<BucketOptionUnavailable>
{
    /// <summary><c>backend_unsupported</c></summary>
    public static BucketOptionUnavailable BackendUnsupported { get; } = new("backend_unsupported");

    /// <summary><c>gateway_release</c></summary>
    public static BucketOptionUnavailable GatewayRelease { get; } = new("gateway_release");

    /// <summary><c>capabilities_unknown</c></summary>
    public static BucketOptionUnavailable CapabilitiesUnknown { get; } = new("capabilities_unknown");

    /// <summary><c>requires_versioning</c></summary>
    public static BucketOptionUnavailable RequiresVersioning { get; } = new("requires_versioning");

    /// <summary><c>not_proven_on_driver</c></summary>
    public static BucketOptionUnavailable NotProvenOnDriver { get; } = new("not_proven_on_driver");

    /// <summary><c>audit_disabled</c></summary>
    public static BucketOptionUnavailable AuditDisabled { get; } = new("audit_disabled");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "backend_unsupported"
                or "gateway_release"
                or "capabilities_unknown"
                or "requires_versioning"
                or "not_proven_on_driver"
                or "audit_disabled";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>backend_unsupported</c></summary>
        public const string BackendUnsupported = "backend_unsupported";

        /// <summary><c>gateway_release</c></summary>
        public const string GatewayRelease = "gateway_release";

        /// <summary><c>capabilities_unknown</c></summary>
        public const string CapabilitiesUnknown = "capabilities_unknown";

        /// <summary><c>requires_versioning</c></summary>
        public const string RequiresVersioning = "requires_versioning";

        /// <summary><c>not_proven_on_driver</c></summary>
        public const string NotProvenOnDriver = "not_proven_on_driver";

        /// <summary><c>audit_disabled</c></summary>
        public const string AuditDisabled = "audit_disabled";
    }

    static BucketOptionUnavailable IStringEnum<BucketOptionUnavailable>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BucketOptionUnavailable(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
