// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What happened to a volume (ADR-0060 D-K).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VolumeLifecycleAction>))]
public readonly partial record struct VolumeLifecycleAction(string Value) : IStringEnum<VolumeLifecycleAction>
{
    /// <summary><c>created</c></summary>
    public static VolumeLifecycleAction Created { get; } = new("created");

    /// <summary><c>resized</c></summary>
    public static VolumeLifecycleAction Resized { get; } = new("resized");

    /// <summary><c>attached</c></summary>
    public static VolumeLifecycleAction Attached { get; } = new("attached");

    /// <summary><c>detached</c></summary>
    public static VolumeLifecycleAction Detached { get; } = new("detached");

    /// <summary><c>deleted</c></summary>
    public static VolumeLifecycleAction Deleted { get; } = new("deleted");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "created" or "resized" or "attached" or "detached" or "deleted";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>created</c></summary>
        public const string Created = "created";

        /// <summary><c>resized</c></summary>
        public const string Resized = "resized";

        /// <summary><c>attached</c></summary>
        public const string Attached = "attached";

        /// <summary><c>detached</c></summary>
        public const string Detached = "detached";

        /// <summary><c>deleted</c></summary>
        public const string Deleted = "deleted";
    }

    static VolumeLifecycleAction IStringEnum<VolumeLifecycleAction>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VolumeLifecycleAction(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
