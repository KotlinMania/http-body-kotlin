#if canImport(Testing)
import Testing
import HttpBody

@Suite("HttpBody Swift Export Tests")
struct HttpBodyExportTests {
    @Test("HttpBody swift module imported cleanly")
    func testSwiftModuleLoads() throws {
        #expect(Bool(true), "HttpBody swift module imported cleanly")
    }
}
#elseif canImport(XCTest)
import XCTest
import HttpBody

final class HttpBodyExportTests: XCTestCase {
    func testSwiftModuleLoads() throws {
        XCTAssertTrue(true, "HttpBody swift module imported cleanly")
    }
}
#endif
