// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A responsibility on a node (ADR-0060 D13.6). The defaults keep who answers today: the owner
/// team holds every role but architect, which the steward team holds when there is one.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ProductRole>))]
public readonly partial record struct ProductRole(string Value) : IStringEnum<ProductRole>
{
    /// <summary><c>analyst</c></summary>
    public static ProductRole Analyst { get; } = new("analyst");

    /// <summary><c>architect</c></summary>
    public static ProductRole Architect { get; } = new("architect");

    /// <summary><c>developer</c></summary>
    public static ProductRole Developer { get; } = new("developer");

    /// <summary><c>tester</c></summary>
    public static ProductRole Tester { get; } = new("tester");

    /// <summary><c>reviewer</c></summary>
    public static ProductRole Reviewer { get; } = new("reviewer");

    /// <summary><c>release_manager</c></summary>
    public static ProductRole ReleaseManager { get; } = new("release_manager");

    /// <summary><c>ops</c></summary>
    public static ProductRole Ops { get; } = new("ops");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "analyst" or "architect" or "developer" or "tester" or "reviewer" or "release_manager" or "ops";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>analyst</c></summary>
        public const string Analyst = "analyst";

        /// <summary><c>architect</c></summary>
        public const string Architect = "architect";

        /// <summary><c>developer</c></summary>
        public const string Developer = "developer";

        /// <summary><c>tester</c></summary>
        public const string Tester = "tester";

        /// <summary><c>reviewer</c></summary>
        public const string Reviewer = "reviewer";

        /// <summary><c>release_manager</c></summary>
        public const string ReleaseManager = "release_manager";

        /// <summary><c>ops</c></summary>
        public const string Ops = "ops";
    }

    static ProductRole IStringEnum<ProductRole>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ProductRole(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
